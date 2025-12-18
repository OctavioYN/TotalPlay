package com.gruposalinas.totalplay.adapters.out.mongo.promotions;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsModel;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsOperationModel;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPPromociones")
public class PromotionsDocument {

  @Id
  private ObjectId id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private PromotionsOperationModel operation;

  public static PromotionsDocument fromDomain(PromotionsModel model){
    PromotionsDocument document = new PromotionsDocument ();

    document.setId (model.getId ());
    document.setTransaction (model.getTransaction ());
    document.setOperation (model.getOperation ());

    return document;
  }

  public PromotionsModel toDomain(){
    PromotionsModel model = new PromotionsModel ();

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

  public PromotionsOperationModel getOperation () {
    return operation;
  }

  public void setOperation (PromotionsOperationModel operation) {
    this.operation = operation;
  }
}
