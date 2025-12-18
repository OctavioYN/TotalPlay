package com.gruposalinas.totalplay.adapters.out.mongo.promotions;

import com.gruposalinas.totalplay.domain.models.promotions.PromotionsModel;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsPaginatedModel;
import com.gruposalinas.totalplay.domain.ports.out.PromotionsRepository;
import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PromotionsRepositoryImpl implements PromotionsRepository {
  private final MongoTemplate mongoTemplate;

  public PromotionsRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public PromotionsPaginatedModel getPromotions(String date, int skip, int limit) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, PromotionsDocument.class);
    long pages =(limit > 0) ?(long) Math.ceil((double) total/limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<PromotionsDocument> documents = mongoTemplate.find(query, PromotionsDocument.class);
    List<PromotionsModel> items = documents.stream().map(PromotionsDocument::toDomain).toList();

    return new PromotionsPaginatedModel(total, pages, items);
  }

  @Override
  public long deletePromotions(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, PromotionsDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<PromotionsModel> getPromotionsByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<PromotionsDocument> documents = mongoTemplate.find(query, PromotionsDocument.class);
    return documents.stream().map(PromotionsDocument::toDomain).toList();
  }
}
