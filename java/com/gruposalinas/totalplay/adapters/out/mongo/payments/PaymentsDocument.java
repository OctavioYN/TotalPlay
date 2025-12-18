package com.gruposalinas.totalplay.adapters.out.mongo.payments;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsOperationModel;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPComisionPagos")
public class PaymentsDocument {
  @Id
  private ObjectId id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private PaymentsOperationModel operation;

  public static PaymentsDocument fromDomain(PaymentsModel model){
    PaymentsDocument document = new PaymentsDocument ();

    document.setId (model.getId ());
    document.setTransaction (model.getTransaction ());
    document.setOperation (model.getOperation ());

    return document;
  }

  public PaymentsModel toDomain(){
    PaymentsModel model = new PaymentsModel ();

    model.setId (this.id);
    model.setTransaction (this.transaction);
    model.setOperation (this.operation);
    return model;
  }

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
