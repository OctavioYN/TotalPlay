package com.gruposalinas.totalplay.adapters.out.mongo.sales;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesOperationModel;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPVentas")
public class SalesDocument {
  @Id
  private ObjectId id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private SalesOperationModel operation;

  public static SalesDocument fromDomain(SalesModel model){
    SalesDocument document = new SalesDocument();
    document.setId(model.getId());
    document.setTransaction(model.getTransaction());
    document.setOperation(model.getOperation());

    return document;
  }

  public SalesModel toDomain(){
    SalesModel model = new SalesModel();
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

  public SalesOperationModel getOperation() {
    return operation;
  }

  public void setOperation(SalesOperationModel operation) {
    this.operation = operation;
  }
}
