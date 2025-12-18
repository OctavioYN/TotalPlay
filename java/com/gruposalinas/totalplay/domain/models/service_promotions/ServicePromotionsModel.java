package com.gruposalinas.totalplay.domain.models.service_promotions;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import org.bson.types.ObjectId;

public class ServicePromotionsModel {
  private ObjectId id;
  private TransactionModel transaction;
  private ServicePromotionsOperationModel operation;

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

  public ServicePromotionsOperationModel getOperation() {
    return operation;
  }

  public void setOperation(ServicePromotionsOperationModel operation) {
    this.operation = operation;
  }
}
