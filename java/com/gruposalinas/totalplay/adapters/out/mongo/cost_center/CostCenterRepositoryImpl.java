package com.gruposalinas.totalplay.adapters.out.mongo.cost_center;

import java.util.List;

import org.springframework.stereotype.Component;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterPaginatedModel;

import com.gruposalinas.totalplay.domain.ports.out.CostCenterRepository;
import com.mongodb.client.result.DeleteResult;

@Component
public class CostCenterRepositoryImpl implements CostCenterRepository {
    private final MongoTemplate mongoTemplate;

    public CostCenterRepositoryImpl(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public CostCenterPaginatedModel getCostCenter(String date, int skip, int limit) {
        Query query = new Query();
        query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));
        
        long total = mongoTemplate.count(query, CostCenterDocument.class);
        long pages =(limit > 0) ?(long) Math.ceil((double) total / limit) : 1;

        query.skip(skip * limit);
        query.limit(limit);

        List<CostCenterDocument> documents = mongoTemplate.find(query, CostCenterDocument.class);
        List<CostCenterModel> items = documents.stream().map(CostCenterDocument::toDomain).toList();
        
        return new CostCenterPaginatedModel(total, pages, items);
    }

    @Override
    public long deleteCostCenter(String date) {
        Query query = new Query();
        query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

        DeleteResult deleteResult = mongoTemplate.remove(query, CostCenterDocument.class);

        return deleteResult.getDeletedCount();
    }

    @Override
    public List<CostCenterModel> getCostCenterByDate(String date) {
        Query query = new Query();
        query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

        List<CostCenterDocument> documents = mongoTemplate.find(query, CostCenterDocument.class);
        return documents.stream().map(CostCenterDocument::toDomain).toList();
    }
}
