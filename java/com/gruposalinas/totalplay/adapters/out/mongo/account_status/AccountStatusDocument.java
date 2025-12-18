package com.gruposalinas.totalplay.adapters.out.mongo.account_status;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusOperationModel;

import org.bson.types.ObjectId;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPCatEstCuentas")
public class AccountStatusDocument {
  @Id
  private ObjectId id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private AccountStatusOperationModel operation;

  public static AccountStatusDocument fromDomain(AccountStatusModel model){
    AccountStatusDocument document = new AccountStatusDocument ();

    document.setId (model.getId ());
    document.setTransaction (model.getTransaction ());
    document.setOperation (model.getOperation ());
    return document;
  }

  public AccountStatusModel toDomain(){
    AccountStatusModel model = new AccountStatusModel ();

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

  public AccountStatusOperationModel getOperation () {
    return operation;
  }

  public void setOperation (AccountStatusOperationModel operation) {
    this.operation = operation;
  }
}
