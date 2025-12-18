package com.gruposalinas.totalplay.adapters.out.mongo.sales;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoSalesRepository extends MongoRepository<SalesDocument, String> {}
