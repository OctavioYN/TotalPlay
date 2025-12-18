package com.gruposalinas.totalplay.domain.models.payments;

import java.util.List;

public class PaymentsPaginated {
  private long total;
  private long pages;
  private List<PaymentsModel> payments;

  public PaymentsPaginated (long total, long pages, List<PaymentsModel> payments) {
    this.total = total;
    this.pages = pages;
    this.payments = payments;
  }

  public long getTotal () {
    return total;
  }

  public void setTotal (long total) {
    this.total = total;
  }

  public long getPages () {
    return pages;
  }

  public void setPages (long pages) {
    this.pages = pages;
  }

  public List<PaymentsModel> getPayments () {
    return payments;
  }

  public void setPayments (List<PaymentsModel> payments) {
    this.payments = payments;
  }
}
