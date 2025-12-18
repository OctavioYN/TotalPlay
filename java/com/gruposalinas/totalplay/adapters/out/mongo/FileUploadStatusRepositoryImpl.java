package com.gruposalinas.totalplay.adapters.out.mongo;

import java.util.Date;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import com.gruposalinas.totalplay.domain.models.FileUploadStatusModel;
import com.gruposalinas.totalplay.domain.ports.out.TotalplayRepository;
import com.mongodb.client.result.UpdateResult;

@Component
public class FileUploadStatusRepositoryImpl implements TotalplayRepository {
    private final MongoTemplate mongoTemplate;

    public FileUploadStatusRepositoryImpl(MongoTemplate mongoTemplate){
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public boolean upsertFileStatus(FileUploadStatusModel model) {
        ObjectId id = model.getId();
        Query query = new Query(Criteria.where("_id").is(id));
        Update update = new Update();

        if (model.getFileName() != null) {
            update.set("file_name", model.getFileName());
        }

        if (model.getStatus() != null) {
            update.set("status", model.getStatus());
        }

        if (model.getCreatedAt() != null) {
            update.set("created_at", model.getCreatedAt());
        }

        if (model.getUpdatedAt() != null) {
            update.set("updated_at", model.getUpdatedAt());
        }

        UpdateResult result = mongoTemplate.upsert(query, update, FileUploadStatusDocument.class);
        return result.getModifiedCount() > 0 || result.getUpsertedId() != null;
    }

    @Override
    public List<FileUploadStatusModel> getFilesStatus(Date startOfDay, Date endOfDay) {
        Query query = new Query();
        query.addCriteria(Criteria.where("created_at").gte(startOfDay).lte(endOfDay));

        List<FileUploadStatusDocument> documents = mongoTemplate.find(query, FileUploadStatusDocument.class);
        return documents.stream().map(FileUploadStatusDocument::toDomain).toList();
    }
}
