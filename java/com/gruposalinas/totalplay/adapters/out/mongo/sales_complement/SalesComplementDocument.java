package com.gruposalinas.totalplay.adapters.out.mongo.sales_complement;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementModel;
import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementOperationModel;

import org.springframework.data.annotation.Id;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPCompVentas")
public class SalesComplementDocument {
  @Id
  private Object id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private SalesComplementOperationModel operation;

  public static SalesComplementDocument fromDomain(SalesComplementModel model){
    SalesComplementDocument document = new SalesComplementDocument();
    document.setId(model.getId());
    document.setTransaction(model.getTransaction());
    document.setOperation(model.getOperation());
    return document;
  }

  public SalesComplementModel toDomain(){
    SalesComplementModel model = new SalesComplementModel();
    model.setId(this.id);
    model.setTransaction(this.transaction);
    model.setOperation(this.operation);
    return model;
  }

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
