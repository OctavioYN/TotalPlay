package com.gruposalinas.totalplay.adapters.out.mongo.account_status;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusPaginatedModel;
import com.gruposalinas.totalplay.domain.ports.out.AccountStatusRepository;
import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import org.springframework.stereotype.Component;

@Component
public class AccountStatusRepositoryImpl implements AccountStatusRepository {
  private final MongoTemplate mongoTemplate;

  public AccountStatusRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public AccountStatusPaginatedModel getAccountStatus(String date, int skip, int limit) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, AccountStatusDocument.class);
    long pages =(limit > 0) ?(long) Math.ceil((double) total / limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<AccountStatusDocument> documents = mongoTemplate.find(query, AccountStatusDocument.class);
    List<AccountStatusModel> items = documents.stream().map(AccountStatusDocument::toDomain).toList();

    return new AccountStatusPaginatedModel(total, pages, items);
  }

  @Override
  public long deleteAccountStatus(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, AccountStatusDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<AccountStatusModel> getAccountStatusByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<AccountStatusDocument> documents = mongoTemplate.find(query, AccountStatusDocument.class);
    return documents.stream().map(AccountStatusDocument::toDomain).toList();
  }
}
