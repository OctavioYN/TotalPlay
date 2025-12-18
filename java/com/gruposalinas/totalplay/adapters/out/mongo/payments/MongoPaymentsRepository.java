package com.gruposalinas.totalplay.adapters.out.mongo.payments;


import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoPaymentsRepository extends MongoRepository<PaymentsDocument, String> {
}
