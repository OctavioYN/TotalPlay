package com.gruposalinas.totalplay.adapters.in.grpc;

import com.gruposalinas.totalplay.domain.models.TransactionModel;

import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementModel;
import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementOperationModel;
import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementPaginatedModel;

import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.GenericResponse;
import general.Transaction;
import com.google.protobuf.Any;

import sales_complement.SalesComplement;
import sales_complement.SalesComplementResponse;
import sales_complement.SalesComplementResponseList;

import java.util.List;

public class SalesComplementGrpcService {
  public static GenericResponse mapToSalesComplementResponse(SalesComplementPaginatedModel paginated){
    List<SalesComplementModel> complementModels = paginated.getSalesComplement();
    List<SalesComplementResponse> data = complementModels.stream().map(model -> {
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

      SalesComplementOperationModel operationModel = model.getOperation();
      SalesComplement operation = SalesComplement.newBuilder()
        .setNumeroCuenta(operationModel.getNumeroCuenta())
        .setCanalCliente(operationModel.getCanalCliente())
        .setSubcanalCliente(operationModel.getSubcanalCliente())
        .setDistrito(operationModel.getDistrito())
        .setDistritoPlaza(operationModel.getDistritoPlaza())
        .setSitioCluster(operationModel.getSitioCluster())
        .setSitioPlaza(operationModel.getSitioPlaza())
        .setSitioRegion(operationModel.getSitioRegion())
        .setSitioDelegacionMunicipio(operationModel.getSitioDelegacionMunicipio())
        .setNumeroSemanaConsulta(operationModel.getNumeroSemanaConsulta())
        .setNumeroMesConsulta(operationModel.getNumeroMesConsulta())
        .setNumeroAnioConsulta(operationModel.getNumeroAnioConsulta())
        .setFechaConsulta(operationModel.getFechaConsulta())
        .build();

      return SalesComplementResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(operation)
        .build();
    }).toList();

    SalesComplementResponseList responseList = SalesComplementResponseList.newBuilder()
      .setTotal(paginated.getTotal())
      .setPages(paginated.getPages())
      .addAllSalesComplement(data)
      .build();

    return GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(responseList))
      .build();
  }
}
