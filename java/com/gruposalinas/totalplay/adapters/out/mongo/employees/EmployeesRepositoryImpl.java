package com.gruposalinas.totalplay.adapters.out.mongo.employees;

import com.gruposalinas.totalplay.domain.models.employees.EmployeesModel;
import com.gruposalinas.totalplay.domain.models.employees.EmployeesPaginatedModel;

import com.gruposalinas.totalplay.domain.ports.out.EmployeesRepository;
import com.mongodb.client.result.DeleteResult;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmployeesRepositoryImpl implements EmployeesRepository {
  private final MongoTemplate mongoTemplate;

  public EmployeesRepositoryImpl(MongoTemplate mongoTemplate){
    this.mongoTemplate = mongoTemplate;
  }

  @Override
  public EmployeesPaginatedModel getEmployees(String date, int skip, int limit) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    long total = mongoTemplate.count(query, EmployeesDocument.class);
    long pages =(limit  > 0) ?(long) Math.ceil((double) total / limit) : 1;

    query.skip(skip*limit);
    query.limit(limit);

    List<EmployeesDocument> documents = mongoTemplate.find(query, EmployeesDocument.class);
    List<EmployeesModel> items = documents.stream().map(EmployeesDocument::toDomain).toList();

    return new EmployeesPaginatedModel(total, pages, items);
  }

  @Override
  public long deleteEmployees(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    DeleteResult deleteResult = mongoTemplate.remove(query, EmployeesDocument.class);

    return deleteResult.getDeletedCount();
  }

  @Override
  public List<EmployeesModel> getEmployeesByDate(String date) {
    Query query = new Query();
    query.addCriteria(Criteria.where("transaccion.fechaHora").regex(date));

    List<EmployeesDocument> documents = mongoTemplate.find(query, EmployeesDocument.class);
    return documents.stream().map(EmployeesDocument::toDomain).toList();
  }
}
