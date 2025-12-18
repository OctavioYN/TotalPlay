package com.gruposalinas.totalplay.adapters.out.mongo.service_promotions;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsOperationModel;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPCatServPromo")
public class ServicePromotionsDocument {
  @Id
  private ObjectId id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private ServicePromotionsOperationModel operation;

  public static ServicePromotionsDocument fromDomain(ServicePromotionsModel model){
    ServicePromotionsDocument document = new ServicePromotionsDocument();
    document.setId(model.getId());
    document.setTransaction(model.getTransaction());
    document.setOperation(model.getOperation());
    return document;
  }

  public ServicePromotionsModel toDomain() {
    ServicePromotionsModel model = new ServicePromotionsModel();
    model.setId(this.id);
    model.setTransaction(this.transaction);
    model.setOperation(this.operation);
    return model;
  }

  public void setId(ObjectId id) {
    this.id = id;
  }

  public void setTransaction(TransactionModel transaction) {
    this.transaction = transaction;
  }

  public void setOperation(ServicePromotionsOperationModel operation) {
    this.operation = operation;
  }
}
