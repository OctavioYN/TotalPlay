package com.gruposalinas.totalplay.adapters.in.grpc;

import com.google.protobuf.Any;
import com.gruposalinas.totalplay.domain.models.TransactionModel;

import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplateModel;
import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplateOperationModel;
import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplatePaginatedModel;

import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import external_template.ExternalTemplate;
import external_template.ExternalTemplateResponse;
import external_template.ExternalTemplateResponseList;
import general.GenericResponse;
import general.Transaction;

import java.util.List;

public class ExternalTemplateGrpcService {

  public static GenericResponse mapToExternalStaffResponse(ExternalTemplatePaginatedModel paginated){
    List<ExternalTemplateModel> externalTemplateModelList = paginated.getexternalTemplate();
    List<ExternalTemplateResponse> data = externalTemplateModelList.stream().map(model ->{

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

      ExternalTemplateOperationModel operationModel = model.getOperation();
      ExternalTemplate operation = ExternalTemplate.newBuilder()
        .setIdEmpleadoAnterior(operationModel.getIdEmpleadoAnterior())
        .setIdEmpleado(operationModel.getIdEmpleado())
        .setIdPosicionEmpleado(operationModel.getIdPosicionEmpleado())
        .setNombreCompleto(operationModel.getNombreCompleto())
        .setNombrePosicion(operationModel.getNombrePosicion())
        .setFechaIngreso(operationModel.getFechaIngreso())
        .setNumeroCentroCosto(operationModel.getNumeroCentroCosto())
        .setNombreCentroCosto(operationModel.getNombreCentroCosto())
        .setTipoNomina(operationModel.getTipoNomina())
        .setNombreDepartamento(operationModel.getNombreDepartamento())
        .setIdFuncionEmpleado(operationModel.getIdFuncionEmpleado())
        .setNombreSociedad(operationModel.getNombreSociedad())
        .setFechaConsulta(operationModel.getFechaConsulta())
        .build();

      return ExternalTemplateResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(operation)
        .build();
    }).toList();

    ExternalTemplateResponseList responseList = ExternalTemplateResponseList.newBuilder()
      .setTotal(paginated.getTotal())
      .setPages(paginated.getPages())
      .addAllExternalStaff(data)
      .build();

    return GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(responseList))
      .build();
  }
}
