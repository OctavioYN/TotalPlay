package com.gruposalinas.totalplay.domain.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.gruposalinas.totalplay.domain.models.FileUploadStatusModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterPaginatedModel;

import com.gruposalinas.totalplay.domain.ports.out.CostCenterRepository;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.DeleteGenericRequest;
import general.ExportGenericRequest;
import general.PaginationGenericRequest;

@Service
public class CostCenterService {
    private final CostCenterRepository costCenterRepository;
    private final EncryptionService encryptionService;
    private final TotalplayService totalplayService;

    public CostCenterService(
        CostCenterRepository costCenterRepository,
        EncryptionService encryptionService,
        TotalplayService totalplayService
    ) {
        this.costCenterRepository = costCenterRepository;
        this.encryptionService = encryptionService;
        this.totalplayService = totalplayService;
    }

    public CostCenterPaginatedModel getCostCenter(PaginationGenericRequest request) {
        return costCenterRepository.getCostCenter(request.getDate(), request.getPage(), request.getSize());
    }

    public long deleteCostCenter(DeleteGenericRequest request) {
        return costCenterRepository.deleteCostCenter(request.getDate());
    }

    @Async
    public void export(ExportGenericRequest request) {
        List<CostCenterModel> records = costCenterRepository.getCostCenterByDate(request.getDate());

        if (records == null || records.isEmpty()) {
            return;
        }

        String fileName = ImmutableValues.COST_CENTER;
        FileUploadStatusModel statusModel = new FileUploadStatusModel();

        statusModel.setId(new ObjectId());
        statusModel.setFileName(fileName);
        statusModel.setStatus(ImmutableValues.SFTP_STATUS_PENDING);
        statusModel.setCreatedAt(new Date());
        statusModel.setUpdatedAt(new Date());
        
        totalplayService.upsertFileStatus(statusModel);

        String fileContent = records.stream()
        .map((CostCenterModel record) -> String.join("|",
            record.getTransaction().getId(), 
            String.valueOf(record.getOperation().getCostCenterNumber()),
            record.getOperation().getDistrict(),
            record.getOperation().getRegion(),
            record.getOperation().getPlaza()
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
