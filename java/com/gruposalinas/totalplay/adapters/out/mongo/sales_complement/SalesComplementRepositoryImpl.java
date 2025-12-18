package com.gruposalinas.totalplay.adapters.out.mongo.sales_complement;

import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementModel;
import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementPaginatedModel;

import com.gruposalinas.totalplay.domain.ports.out.SalesComplementRepository;
import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SalesComplementRepositoryImpl implements SalesComplementRepository {
  private final MongoTemplate mongoTemplate;

  public SalesComplementRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public SalesComplementPaginatedModel getSalesComplement(String date, int skip, int limit) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, SalesComplementDocument.class);
    long pages =(limit > 0) ?(long) Math.ceil((double) total/limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<SalesComplementDocument> documents = mongoTemplate.find(query, SalesComplementDocument.class);
    List<SalesComplementModel> items = documents.stream().map(SalesComplementDocument::toDomain).toList();

    return new SalesComplementPaginatedModel(total, pages, items);
  }

  @Override
  public long deleteSalesComplement(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, SalesComplementDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<SalesComplementModel> getSalesComplementByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<SalesComplementDocument> documents = mongoTemplate.find(query, SalesComplementDocument.class);
    return documents.stream().map(SalesComplementDocument::toDomain).toList();
  }
}
