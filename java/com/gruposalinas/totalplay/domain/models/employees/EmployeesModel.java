package com.gruposalinas.totalplay.domain.models.employees;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import org.bson.types.ObjectId;

public class EmployeesModel {

  private ObjectId id;
  private TransactionModel transaction;
  private EmployeesOperationModel operation;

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

  public EmployeesOperationModel getOperation() {
    return operation;
  }

  public void setOperation(EmployeesOperationModel operation) {
    this.operation = operation;
  }
}
