package com.gruposalinas.totalplay.adapters.in.grpc;

import com.google.protobuf.Any;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesOperationModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesPaginatedModel;

import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.GenericResponse;
import general.Transaction;

import sales.Sales;
import sales.SalesDate;
import sales.SalesResponse;
import sales.SalesResponseList;

import java.util.List;

public class SalesGrpcService {
  public static GenericResponse mapToSalesResponse(SalesPaginatedModel paginated){
    List<SalesModel> salesModels = paginated.getSalesModels();
    List<SalesResponse> data = salesModels.stream().map(model ->{
      TransactionModel transactionModel = model.getTransaction();
      Transaction transaction = Transaction.newBuilder()
        .setId(transactionModel.getId())
        .setNombre(transactionModel.getName())
        .setAccion(transactionModel.getAction())
        .setFechaInicioProceso(transactionModel.getProcessStartDate())
        .setFechaFinProceso(transactionModel.getProcessEndDate())
        .setEnviadoAVaricent(transactionModel.getSentToVaricent())
        .build();

      SalesOperationModel.Fecha salesDate = model.getOperation().getFecha();
      SalesDate dates = SalesDate.newBuilder()
        .setContratacion(salesDate.getContratacion())
        .setActivacion(salesDate.getContratacion())
        .setOperacion(salesDate.getOperacion())
        .setConsulta(salesDate.getConsulta())
        .build();

      SalesOperationModel operationModel = model.getOperation();
      Sales operation = Sales.newBuilder()
        .setIdEmpresa(operationModel.getIdEmpresa())
        .setNumeroFolio(operationModel.getNumeroFolio())
        .setNumeroCuenta(operationModel.getNumeroCuenta())
        .setNumeroVendedor(operationModel.getNumeroVendedor())
        .setIdPaquete(operationModel.getIdPaquete())
        .setNumeroAdicional(operationModel.getNumeroAdicional())
        .setNombrePaquete(operationModel.getNombrePaquete())
        .setNumeroCliente(operationModel.getNumeroCliente())
        .setNombreCliente(operationModel.getNombreCliente())
        .setFecha(dates)
        .setIdTipoServicio(operationModel.getIdTipoServicio())
        .setIdEstatusCliente(operationModel.getIdEstatusCliente())
        .setIdTipoPago(operationModel.getIdTipoPago())
        .setNombreUsuarioCarga(operationModel.getNombreUsuarioCarga())
        .setNumeroAnioConsulta(operationModel.getNumeroAnioConsulta())
        .setNumeroMesConsulta(operationModel.getNumeroMesConsulta())
        .setNumeroSemanaConsulta(operationModel.getNumeroSemanaConsulta())
        .setIdComision(operationModel.getIdComision())
        .setIdTipoPagoAnterior(operationModel.getIdTipoPagoAnterior())
        .setIdReglaAplicada(operationModel.getIdReglaAplicada())
        .setIdAuxiliar(operationModel.getIdAuxiliar())
        .setTipoPromocion(operationModel.getTipoPromocion())
        .setCodigoEmbajador(operationModel.getCodigoEmbajador())
        .setCanalVenta(operationModel.getCanalVenta())
        .setCanalReferido(operationModel.getCanalReferido())
        .build();

      return SalesResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(operation)
        .build();
    }).toList();

    SalesResponseList responseList = SalesResponseList.newBuilder()
      .setTotal(paginated.getTotal())
      .setPages(paginated.getPages())
      .addAllSales(data)
      .build();

    return GenericResponse.newBuilder()
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setCode(200)
      .setData(Any.pack(responseList))
      .build();
  }
}
