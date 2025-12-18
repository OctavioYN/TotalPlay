package com.gruposalinas.totalplay.adapters.out.mongo.employees;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.employees.EmployeesModel;
import com.gruposalinas.totalplay.domain.models.employees.EmployeesOperationModel;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPComisionEmple")
public class EmployeesDocument {
  @Id
  private ObjectId id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private EmployeesOperationModel operation;

  public static EmployeesDocument fromDomain(EmployeesModel model){
    EmployeesDocument document = new EmployeesDocument();

    document.setId(model.getId());
    document.setTransaction(model.getTransaction());
    document.setOperation(model.getOperation());
    return document;
  }

  public EmployeesModel toDomain(){
    EmployeesModel model = new EmployeesModel();

    model.setId(this.id);
    model.setTransaction(this.transaction);
    model.setOperation(this.operation);

    return model;
  }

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
