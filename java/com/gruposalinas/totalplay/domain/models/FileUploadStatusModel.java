package com.gruposalinas.totalplay.domain.models;

import java.util.Date;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

public class FileUploadStatusModel {
    @Id
    @Field("_id")
    private ObjectId id;

    @Field("file_name")
    private String fileName;

    @Field("status")
    private String status;

    @Field("created_at")
    private Date created_at;

    @Field("updated_at")
    private Date updated_at;

    public ObjectId getId() {
        return id;
    }
    
    public void setId(ObjectId id) {
        this.id = id;
    }
    
    public String getFileName() {
        return fileName;
    }
    
    public void setFileName(String fileName) {
        this.fileName = fileName;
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
