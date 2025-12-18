package com.gruposalinas.totalplay.domain.models.promotions;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import org.bson.types.ObjectId;

public class PromotionsModel {
  private ObjectId id;
  private TransactionModel transaction;
  private PromotionsOperationModel operation;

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

  public PromotionsOperationModel getOperation() {
    return operation;
  }

  public void setOperation(PromotionsOperationModel operation) {
    this.operation = operation;
  }
}
