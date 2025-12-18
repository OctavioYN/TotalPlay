package com.gruposalinas.totalplay.adapters.out.mongo;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoFileUploadStatusRepository extends MongoRepository<FileUploadStatusDocument, ObjectId> {}
