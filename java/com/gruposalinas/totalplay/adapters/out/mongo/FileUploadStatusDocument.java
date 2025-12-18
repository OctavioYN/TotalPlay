package com.gruposalinas.totalplay.adapters.out.mongo;

import java.util.Date;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.gruposalinas.totalplay.domain.models.FileUploadStatusModel;

@Document(collection = "files_status")
public class FileUploadStatusDocument {
    @Id
    @Field("_id")
    private ObjectId id;

    @Field("file_name")
    private String file_name;

    @Field("status")
    private String status;

    @Field("created_at")
    private Date created_at;

    @Field("updated_at")
    private Date updated_at;

    public static FileUploadStatusDocument fromDomain(FileUploadStatusModel model){
        FileUploadStatusDocument document = new FileUploadStatusDocument();

        document.setId(model.getId());
        document.setFileName(model.getFileName());
        document.setStatus(model.getStatus());
        document.setCreatedAt(model.getCreatedAt());
        document.setUpdatedAt(model.getUpdatedAt());

        return document;
    }

    public FileUploadStatusModel toDomain(){
        FileUploadStatusModel model = new FileUploadStatusModel();
    
        model.setId(this.id);
        model.setFileName(this.file_name);
        model.setStatus(this.status);
        model.setCreatedAt(this.created_at);
        model.setUpdatedAt(this.updated_at);

        return model;
    }

    public ObjectId getId() {
        return id;
    }
    
    public void setId(ObjectId id) {
        this.id = id;
    }
    
    public String getFileName() {
        return file_name;
    }
    
    public void setFileName(String file_name) {
        this.file_name = file_name;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Date getCreatedAt() {
        return created_at;
    }
    
    public void setCreatedAt(Date created_at) {
        this.created_at = created_at;
    }
    
    public Date getUpdatedAt() {
        return updated_at;
    }
    
    public void setUpdatedAt(Date updated_at) {
        this.updated_at = updated_at;
    }
}
