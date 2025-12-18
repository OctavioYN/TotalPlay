package com.gruposalinas.totalplay.adapters.in.grpc;

import com.google.protobuf.Any;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsOperationModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsPaginatedModel;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.GenericResponse;
import general.Transaction;

import service_promotions.ServicePromotions;
import service_promotions.ServicePromotionsResponse;
import service_promotions.ServicePromotionsResponseList;

import java.util.List;

public class ServicePromotionsGrpcService {
  public static GenericResponse mapToServicePromotionsResponse(ServicePromotionsPaginatedModel paginated){
    List<ServicePromotionsModel> promotionsModels = paginated.getServicePromotionsModels();
    List<ServicePromotionsResponse> data = promotionsModels.stream().map(model ->{
      TransactionModel transactionModel = model.getTransaction();
      Transaction transaction = Transaction.newBuilder()
        .setId(transactionModel.getId())
        .setFechaHora(transactionModel.getDateHour())
        .setNombre(transactionModel.getName())
        .setAccion(transactionModel.getAction())
        .setFechaInicioProceso(transactionModel.getProcessStartDate())
        .setFechaFinProceso(transactionModel.getProcessEndDate())
        .setEnviadoAVaricent(transactionModel.getSentToVaricent())
        .build();

      ServicePromotionsOperationModel operationModel = model.getOperation();
      ServicePromotions operation = ServicePromotions.newBuilder()
        .setIdPromocion(operationModel.getIdPromocion())
        .setIdServicio(operationModel.getIdServicio())
        .setDescripcionEstatus(operationModel.getDescripcionEstatus())
        .setTipoPromocion(operationModel.getTipoPromocion())
        .setFechaConsulta(operationModel.getFechaConsulta())
        .build();

      return ServicePromotionsResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(operation)
        .build();
    }).toList();

    ServicePromotionsResponseList responseList = ServicePromotionsResponseList.newBuilder()
      .setTotal(paginated.getTotal())
      .setPages(paginated.getPages())
      .addAllServPromotions(data)
      .build();

    return GenericResponse.newBuilder()
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setCode(200)
      .setData(Any.pack(responseList))
      .build();
  }
}
