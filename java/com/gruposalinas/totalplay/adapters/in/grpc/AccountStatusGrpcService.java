package com.gruposalinas.totalplay.adapters.in.grpc;

import account_status.AccountStatus;
import account_status.AccountStatusResponse;
import account_status.AccountStatusResponseList;
import com.google.protobuf.Any;
import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusOperationModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusPaginatedModel;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;
import general.GenericResponse;
import general.Transaction;

import java.util.List;

public class AccountStatusGrpcService {
  public static GenericResponse mapToAccountStatusResponse(AccountStatusPaginatedModel paginated){
    List<AccountStatusModel> accountStatusModelList = paginated.getAccountStatusModelList();
    List<AccountStatusResponse> data = accountStatusModelList.stream().map( model ->{
      TransactionModel transactionModel = model.getTransaction();
      Transaction transaction = Transaction.newBuilder()
        .setId(transactionModel.getId())
        .setNombre(transactionModel.getName())
        .setAccion(transactionModel.getAction())
        .setFechaHora(transactionModel.getDateHour())
        .setFechaInicioProceso(transactionModel.getProcessStartDate())
        .setFechaFinProceso(transactionModel.getProcessEndDate())
        .setEnviadoAVaricent(transactionModel.getSentToVaricent())
        .build();

      AccountStatusOperationModel operationModel = model.getOperation();
      AccountStatus operation = AccountStatus.newBuilder()
        .setNumeroCuenta(operationModel.getNumeroCuenta())
        .setIdEstatus(operationModel.getIdEstatus())
        .setFechaConsulta(operationModel.getFechaConsulta())
        .build();

      return AccountStatusResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(operation)
        .build();
    }).toList();

    AccountStatusResponseList responseList = AccountStatusResponseList.newBuilder()
      .setTotal(paginated.getTotal())
      .setPages(paginated.getPages())
      .addAllAccountStatus(data)
      .build();

    return GenericResponse.newBuilder()
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setCode(200)
      .setData(Any.pack(responseList))
      .build();
  }
}
