package com.gruposalinas.totalplay.domain.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.gruposalinas.totalplay.domain.models.FileUploadStatusModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusPaginatedModel;
import com.gruposalinas.totalplay.domain.ports.out.AccountStatusRepository;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.DeleteGenericRequest;
import general.ExportGenericRequest;
import general.PaginationGenericRequest;

@Service
public class AccountStatusService {
  private final AccountStatusRepository accountStatusRepository;
  private final EncryptionService encryptionService;
  private final TotalplayService totalplayService;

  public AccountStatusService(
    AccountStatusRepository accountStatusRepository,
    EncryptionService encryptionService,
    TotalplayService totalplayService
  ) {
    this.accountStatusRepository = accountStatusRepository;
    this.encryptionService = encryptionService;
    this.totalplayService = totalplayService;
  }

  public AccountStatusPaginatedModel getAccountStatus(PaginationGenericRequest request){
    return accountStatusRepository.getAccountStatus(request.getDate(), request.getPage(), request.getSize());
  }

  public long deleteAccountStatus(DeleteGenericRequest request){
    return accountStatusRepository.deleteAccountStatus(request.getDate());
  }

  @Async
  public void export(ExportGenericRequest request) {
    List<AccountStatusModel> records = accountStatusRepository.getAccountStatusByDate(request.getDate());

    if (records == null || records.isEmpty()) {
      return;
    }

    String fileName = ImmutableValues.ACCOUNT_STATUS;
    FileUploadStatusModel statusModel = new FileUploadStatusModel();

    statusModel.setId(new ObjectId());
    statusModel.setFileName(fileName);
    statusModel.setStatus(ImmutableValues.SFTP_STATUS_PENDING);
    statusModel.setCreatedAt(new Date());
    statusModel.setUpdatedAt(new Date());
    
    totalplayService.upsertFileStatus(statusModel);

    String fileContent = records.stream()
      .map((AccountStatusModel record) -> String.join("|",
        record.getTransaction().getId(), 
        record.getOperation().getNumeroCuenta(),
        String.valueOf(record.getOperation().getIdEstatus()),
        record.getOperation().getFechaConsulta()
      ))
    .collect(Collectors.joining("\n"));

    try {
      String pathEncrypted = encryptionService.generateFileEncrypt(fileName, fileContent);
      Boolean uploadFile = encryptionService.uploadFile(pathEncrypted, ImmutableValues.SFTP_PATH);

      if (!uploadFile) {
        statusModel.setStatus(ImmutableValues.SFTP_STATUS_ERROR);
        statusModel.setUpdatedAt(new Date());
        totalplayService.upsertFileStatus(statusModel);
      } else {
        statusModel.setStatus(ImmutableValues.SFTP_STATUS_COMPLETED);
        statusModel.setUpdatedAt(new Date());
        totalplayService.upsertFileStatus(statusModel);
      }
      
    } catch (Exception e) {
      statusModel.setStatus(ImmutableValues.SFTP_STATUS_ERROR);
      statusModel.setUpdatedAt(new Date());
      totalplayService.upsertFileStatus(statusModel);
    }
  }
}
