package com.gruposalinas.totalplay.adapters.out.mongo.sales;

import com.gruposalinas.totalplay.domain.models.sales.SalesModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesPaginatedModel;
import com.gruposalinas.totalplay.domain.ports.out.SalesRespository;

import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SalesRepositoryImpl implements SalesRespository {
  private MongoTemplate mongoTemplate;

  public SalesRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public SalesPaginatedModel getSales(String date, int skip, int limit) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, SalesDocument.class);
    long pages =(limit > 0) ?(long) Math.ceil((double) total/limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<SalesDocument> documents = mongoTemplate.find(query, SalesDocument.class);
    List<SalesModel> items = documents.stream().map(SalesDocument::toDomain).toList();

    return new SalesPaginatedModel(total, pages, items);
  }

  @Override
  public long deleteSales(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, SalesDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<SalesModel> getSalesByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<SalesDocument> documents = mongoTemplate.find(query, SalesDocument.class);
    return documents.stream().map(SalesDocument::toDomain).toList();
  }
}
