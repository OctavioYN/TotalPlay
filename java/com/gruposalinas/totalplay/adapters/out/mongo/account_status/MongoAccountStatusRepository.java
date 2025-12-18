package com.gruposalinas.totalplay.adapters.out.mongo.account_status;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoAccountStatusRepository extends MongoRepository<AccountStatusDocument, String> {}
