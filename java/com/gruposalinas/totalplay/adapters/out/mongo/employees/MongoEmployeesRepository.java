package com.gruposalinas.totalplay.adapters.out.mongo.employees;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoEmployeesRepository extends MongoRepository<EmployeesDocument, String> {}
