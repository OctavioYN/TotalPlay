package com.gruposalinas.totalplay.domain.models.account_status;

import com.gruposalinas.totalplay.domain.models.TransactionModel;

import org.bson.types.ObjectId;

public class AccountStatusModel {
  private ObjectId id;
  private TransactionModel transaction;
  private AccountStatusOperationModel operation;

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

  public AccountStatusOperationModel getOperation() {
    return operation;
  }

  public void setOperation(AccountStatusOperationModel operation) {
    this.operation = operation;
  }
}
