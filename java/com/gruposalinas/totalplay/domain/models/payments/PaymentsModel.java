package com.gruposalinas.totalplay.domain.models.payments;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import org.bson.types.ObjectId;

public class PaymentsModel {

  private ObjectId id;
  private TransactionModel transaction;
  private PaymentsOperationModel operation;

  public ObjectId getId () {
    return id;
  }

  public void setId (ObjectId id) {
    this.id = id;
  }

  public TransactionModel getTransaction () {
    return transaction;
  }

  public void setTransaction (TransactionModel transaction) {
    this.transaction = transaction;
  }

  public PaymentsOperationModel getOperation () {
    return operation;
  }

  public void setOperation (PaymentsOperationModel operation) {
    this.operation = operation;
  }
}
