package com.gruposalinas.totalplay.adapters.out.mongo.external_template;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplateModel;
import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplateOperationModel;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPPlantillaExt")
public class ExternalTemplateDocument {
  @Id
  private ObjectId id;

  @Field("transaccion")
  private TransactionModel transaction;

  @Field("operacion")
  private ExternalTemplateOperationModel operacion;

  public static ExternalTemplateDocument fromDomain(ExternalTemplateModel model){
    ExternalTemplateDocument document = new ExternalTemplateDocument();

    document.setId(model.getId());
    document.setTransaction(model.getTransaction());
    document.setOperacion(model.getOperation());
    return document;
  }

  public ExternalTemplateModel toDomain(){
    ExternalTemplateModel model = new ExternalTemplateModel();

    model.setId(this.id);
    model.setTransaction(this.transaction);
    model.setOperation(this.operacion);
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

  public ExternalTemplateOperationModel getOperacion() {
    return operacion;
  }

  public void setOperacion(ExternalTemplateOperationModel operacion) {
    this.operacion = operacion;
  }
}
