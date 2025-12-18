package com.gruposalinas.totalplay.domain.models.sales;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import org.bson.types.ObjectId;

public class SalesModel {
  private ObjectId id;
  private TransactionModel transaction;
  private SalesOperationModel operation;

  public ObjectId getId() {
    return id;
  }

  public void setId(ObjectId id) {
    this.id = id;
  }

  public TransactionModel getTransaction() {
    return transaction;
  }

  public void setTransaction(TransactionModel transaction) {
    this.transaction = transaction;
  }

  public SalesOperationModel getOperation() {
    return operation;
  }

  public void setOperation(SalesOperationModel operation) {
    this.operation = operation;
  }
}
