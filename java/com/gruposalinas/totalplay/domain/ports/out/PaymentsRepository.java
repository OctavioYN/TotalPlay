package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.payments.PaymentsModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsPaginated;

public interface PaymentsRepository {
  PaymentsPaginated getPayments(String date, int skip, int limit);
  long deletePayments(String date);
  List<PaymentsModel> getPaymentsByDate(String date);
}
