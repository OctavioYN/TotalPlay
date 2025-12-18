package com.gruposalinas.totalplay.adapters.out.mongo.service_promotions;

import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsPaginatedModel;

import com.gruposalinas.totalplay.domain.ports.out.ServicePromotionsRepository;
import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ServicePromotionsRepositoryImpl implements ServicePromotionsRepository {
  private final MongoTemplate mongoTemplate;

  public ServicePromotionsRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public ServicePromotionsPaginatedModel getServicePromotions(String date, int skip, int limit) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, ServicePromotionsDocument.class);
    long pages =(limit > 0) ?(long) Math.ceil((double) total/limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<ServicePromotionsDocument> documents = mongoTemplate.find(query, ServicePromotionsDocument.class);
    List<ServicePromotionsModel> items = documents.stream().map(ServicePromotionsDocument::toDomain).toList();

    return new ServicePromotionsPaginatedModel(total, pages, items);
  }

  @Override
  public long deleteServicePromotions(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, ServicePromotionsDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<ServicePromotionsModel> getServicePromotionsByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<ServicePromotionsDocument> documents = mongoTemplate.find(query, ServicePromotionsDocument.class);
    return documents.stream().map(ServicePromotionsDocument::toDomain).toList();
  }
}
