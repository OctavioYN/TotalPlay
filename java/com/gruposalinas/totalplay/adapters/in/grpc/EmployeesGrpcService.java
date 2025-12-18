package com.gruposalinas.totalplay.adapters.in.grpc;

import com.google.protobuf.Any;
import com.gruposalinas.totalplay.domain.models.TransactionModel;

import com.gruposalinas.totalplay.domain.models.employees.EmployeesModel;
import com.gruposalinas.totalplay.domain.models.employees.EmployeesOperationModel;
import com.gruposalinas.totalplay.domain.models.employees.EmployeesPaginatedModel;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import employees.Employees;
import employees.EmployeesResponse;
import employees.EmployeesResponseList;

import general.GenericResponse;
import general.Transaction;

import java.util.List;

public class EmployeesGrpcService {
  public static GenericResponse matToEmployeesResponse(EmployeesPaginatedModel paginated){
    List<EmployeesModel> externalStaffModelList = paginated.getEmployees();
    List<EmployeesResponse> data = externalStaffModelList.stream().map(employeesModel -> {
      TransactionModel transactionModel = employeesModel.getTransaction();
      Transaction transaction = Transaction.newBuilder()
        .setId(transactionModel.getId())
        .setFechaHora(transactionModel.getDateHour())
        .setNombre(transactionModel.getName())
        .setAccion(transactionModel.getAction())
        .setFechaInicioProceso(transactionModel.getProcessStartDate())
        .setFechaFinProceso(transactionModel.getProcessEndDate())
        .setEnviadoAVaricent(transactionModel.getSentToVaricent())
        .build();

      EmployeesOperationModel operationModel = employeesModel.getOperation();
      Employees operation = Employees.newBuilder()
        .setNumeroEmpleado(operationModel.getNumeroEmpleado())
        .setNombreEmpleado(operationModel.getNombreEmpleado())
        .setIdFuncionSap(operationModel.getIdFuncionSap())
        .setNombrePuesto(operationModel.getNombrePuesto())
        .setEmpleadoActivo(operationModel.getEmpleadoActivo())
        .setFechaIngreso(operationModel.getFechaIngreso())
        .setNombreSubdivision(operationModel.getNombreSubdivision())
        .setTipoConsulta(operationModel.getTipoConsulta())
        .setFechaModificacion(operationModel.getFechaModificacion())
        .setNombreOrdenador(operationModel.getNombreOrdenador())
        .setIdTipoEsquema(operationModel.getIdTipoEsquema())
        .setNumeroCentroCosto(operationModel.getNumeroCentroCosto())
        .setCalificacion(operationModel.getCalificacion())
        .setPeriodoPago(operationModel.getPeriodoPago())
        .setFechaConsulta(operationModel.getFechaConsulta())
        .build();

      return EmployeesResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(operation)
        .build();
    }).toList();

    EmployeesResponseList responseList = EmployeesResponseList.newBuilder()
      .setTotal(paginated.getTotal())
      .setPages(paginated.getPages())
      .addAllEmployees(data)
      .build();

    return GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(responseList))
      .build();
  }
}
