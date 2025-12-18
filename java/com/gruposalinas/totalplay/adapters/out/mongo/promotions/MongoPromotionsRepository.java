package com.gruposalinas.totalplay.adapters.out.mongo.promotions;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoPromotionsRepository extends MongoRepository<PromotionsDocument, String> {
}
