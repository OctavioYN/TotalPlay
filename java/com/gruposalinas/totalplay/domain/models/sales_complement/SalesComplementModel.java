package com.gruposalinas.totalplay.domain.models.sales_complement;

import com.gruposalinas.totalplay.domain.models.TransactionModel;

public class SalesComplementModel {
  private Object id;
  private TransactionModel transaction;
  private SalesComplementOperationModel operation;

  public Object getId() {
    return id;
  }

  public void setId(Object id) {
    this.id = id;
  }

  public TransactionModel getTransaction() {
    return transaction;
  }

  public void setTransaction(TransactionModel transaction) {
    this.transaction = transaction;
  }

  public SalesComplementOperationModel getOperation() {
    return operation;
  }

  public void setOperation(SalesComplementOperationModel operation) {
    this.operation = operation;
  }
}
