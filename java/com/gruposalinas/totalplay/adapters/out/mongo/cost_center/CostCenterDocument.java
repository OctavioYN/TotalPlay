package com.gruposalinas.totalplay.adapters.out.mongo.cost_center;

import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterOperationModel;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "TPCatalogoCeCo")
public class CostCenterDocument {
    @Id
    private ObjectId id;

    @Field("transaccion")
    private TransactionModel transaction;

    @Field("operacion")
    private CostCenterOperationModel operation;

    public static CostCenterDocument fromDomain(CostCenterModel model) {
        CostCenterDocument document = new CostCenterDocument();
        
        document.setId(model.getId());
        document.setTransaction(model.getTransaction());
        document.setOperation(model.getOperation());
        
        return document;
    }

    public CostCenterModel toDomain() {
        CostCenterModel model = new CostCenterModel();
        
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

    public CostCenterOperationModel getOperation() {
        return operation;
    }

    public void setOperation(CostCenterOperationModel operation) {
        this.operation = operation;
    }
}
