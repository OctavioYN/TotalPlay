package com.gruposalinas.totalplay.domain.models.cost_center;

import org.bson.types.ObjectId;

import com.gruposalinas.totalplay.domain.models.TransactionModel;

public class CostCenterModel {
    private ObjectId id;
    private TransactionModel transaction;
    private CostCenterOperationModel operation;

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
