package com.gruposalinas.totalplay.adapters.in.grpc;

import com.google.protobuf.Any;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsOperationModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsPaginated;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.GenericResponse;
import general.Transaction;

import payments.Payments;
import payments.PaymentsResponse;
import payments.PaymentsResponseList;

import java.util.List;

public class PaymentsGrpcService {
  public static GenericResponse mapToPaymentsResponse(PaymentsPaginated paginated){
    List<PaymentsModel> paymentsModelList = paginated.getPayments();
    List<PaymentsResponse> data = paymentsModelList.stream().map(model -> {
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

      PaymentsOperationModel operationModel = model.getOperation();
      Payments payments = Payments.newBuilder()
        .setNumeroCuenta(operationModel.getNumeroCuenta())
        .setFechaHoraPago(operationModel.getFechaHoraPago())
        .setSaldo(operationModel.getSaldo())
        .setMontoPago(operationModel.getMontoPago())
        .setFechaHoraActivacion(operationModel.getFechaHoraActivacion())
        .setStatus(operationModel.getStatus())
        .setFechaConsulta(operationModel.getFechaConsulta())
        .build();

      return PaymentsResponse.newBuilder()
        .setTransaction(transaction)
        .setOperation(payments)
        .build();
    }).toList();

  PaymentsResponseList responseList = PaymentsResponseList.newBuilder()
    .setTotal(paginated.getTotal())
    .setPages(paginated.getPages())
    .addAllPayments(data)
    .build();

  return GenericResponse.newBuilder()
    .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
    .setCode(200)
    .setData(Any.pack(responseList))
    .build();
  }
}
