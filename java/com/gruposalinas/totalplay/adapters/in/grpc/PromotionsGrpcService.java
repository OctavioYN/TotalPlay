package com.gruposalinas.totalplay.adapters.in.grpc;

import com.google.protobuf.Any;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsModel;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsOperationModel;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsPaginatedModel;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.GenericResponse;
import general.Transaction;

import promotions.Promotions;
import promotions.PromotionsDate;
import promotions.PromotionsResponse;
import promotions.PromotionsResponseList;

import java.util.List;

public class PromotionsGrpcService {
  public static GenericResponse mapToPromotions(PromotionsPaginatedModel paginated){
    List<PromotionsModel> promotionsModels = paginated.getPromotionsModels();
    List<PromotionsResponse> data = promotionsModels.stream().map(model ->{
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

      PromotionsOperationModel.Fecha operationsDate = model.getOperation().getFecha();
      PromotionsDate dates = PromotionsDate.newBuilder()
        .setCreacionProducto(operationsDate.getCreacionProducto())
        .setInicioCobro(operationsDate.getCreacionProducto())
        .setFinCobro(operationsDate.getFinCobro())
        .setFinCompra(operationsDate.getFinCompra())
        .build();

      PromotionsOperationModel operationModel = model.getOperation();
      Promotions operation = Promotions.newBuilder()
        .setEmpresa(operationModel.getEmpresa())
        .setNumeroCuenta(operationModel.getNumeroCuenta())
        .setPlan(operationModel.getPlan())
        .setNombreProducto(operationModel.getNombreProducto())
        .setDescripcion(operationModel.getDescripcion())
        .setTipoAccion(operationModel.getTipoAccion())
        .setPrecioNeto(operationModel.getPrecioNeto())
        .setPrecioBruto(operationModel.getPrecioBruto())
        .setCantidad(operationModel.getCantidad())
        .setFecha(dates)
        .setServicioEstatus(operationModel.getServicioEstatus())
        .setIdProductoTipo(operationModel.getIdProductoTipo())
        .setIdProducto(operationModel.getIdProducto())
        .setEstatusProducto(operationModel.getEstatusProducto())
        .setTipoServicio(operationModel.getTipoServicio())
        .setIdPaquete(operationModel.getIdPaquete())
        .setFechaConsulta(operationModel.getFechaConsulta())
        .build();

      return PromotionsResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(operation)
        .build();
    }).toList();

    PromotionsResponseList responseList = PromotionsResponseList.newBuilder()
      .setTotal(paginated.getTotal())
      .setPages(paginated.getPages())
      .addAllPromotions(data)
      .build();

    return GenericResponse.newBuilder()
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setCode(200)
      .setData(Any.pack(responseList))
      .build();
  }
}
