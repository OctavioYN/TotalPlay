package com.gruposalinas.totalplay.adapters.out.mongo.payments;

import com.gruposalinas.totalplay.domain.models.payments.PaymentsModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsPaginated;

import com.gruposalinas.totalplay.domain.ports.out.PaymentsRepository;
import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Component;

import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

@Component
public class PaymentsRepositoryImpl implements PaymentsRepository {
  private final MongoTemplate mongoTemplate;

  public PaymentsRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public PaymentsPaginated getPayments(String date, int skip, int limit){
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, PaymentsDocument.class);
    long pages =(limit > 0) ?(long) Math.ceil((double) total / limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<PaymentsDocument> documents = mongoTemplate.find(query, PaymentsDocument.class);
    List<PaymentsModel> items = documents.stream().map(PaymentsDocument::toDomain).toList();

    return new PaymentsPaginated(total, pages, items);
  }

  @Override
  public long deletePayments(String date){
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, PaymentsDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<PaymentsModel> getPaymentsByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<PaymentsDocument> documents = mongoTemplate.find(query, PaymentsDocument.class);
    return documents.stream().map(PaymentsDocument::toDomain).toList();
  }
}
