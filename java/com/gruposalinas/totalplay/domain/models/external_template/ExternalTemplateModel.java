package com.gruposalinas.totalplay.domain.models.external_template;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import org.bson.types.ObjectId;

public class ExternalTemplateModel {
  private ObjectId id;
  private TransactionModel transaction;
  private ExternalTemplateOperationModel operation;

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

  public ExternalTemplateOperationModel getOperation() {
    return operation;
  }

  public void setOperation(ExternalTemplateOperationModel operation) {
    this.operation = operation;
  }
}
