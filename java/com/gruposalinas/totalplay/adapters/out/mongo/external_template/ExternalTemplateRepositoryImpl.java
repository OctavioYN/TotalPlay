package com.gruposalinas.totalplay.adapters.out.mongo.external_template;

import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplateModel;
import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplatePaginatedModel;

import com.gruposalinas.totalplay.domain.ports.out.ExternalTemplateRepository;
import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExternalTemplateRepositoryImpl implements ExternalTemplateRepository {
  private final MongoTemplate mongoTemplate;

  public ExternalTemplateRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public ExternalTemplatePaginatedModel getExternalTemplate(String date, int skip, int limit) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, ExternalTemplateDocument.class);
    long pages =(limit  > 0) ?(long) Math.ceil((double) total / limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<ExternalTemplateDocument> documents = mongoTemplate.find(query, ExternalTemplateDocument.class);
    List<ExternalTemplateModel> items = documents.stream().map(ExternalTemplateDocument::toDomain).toList();

    return new ExternalTemplatePaginatedModel(total, pages, items);
  }

  @Override
  public long deleteExternalTemplate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, ExternalTemplateDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<ExternalTemplateModel> getExternalTemplateByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<ExternalTemplateDocument> documents = mongoTemplate.find(query, ExternalTemplateDocument.class);
    return documents.stream().map(ExternalTemplateDocument::toDomain).toList();
  }
}
