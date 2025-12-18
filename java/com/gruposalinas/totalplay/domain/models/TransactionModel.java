package com.gruposalinas.totalplay.domain.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

public class TransactionModel {
    @Id
    @Field("_id")
    private String id;

    @Field("nombre")
    private String name;

    @Field("accion")
    private String action;

    @Field("fechaHora")
    private String date_hour;

    @Field("fechaInicioProceso")
    private String process_start_date;
    
    @Field("fechaFinProceso")
    private String process_end_date;
    
    @Field("enviadoAVaricent")
    private Integer sent_to_varicent;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    } 

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getDateHour() {
        return date_hour;
    }

    public void setDateHour(String date_hour) {
        this.date_hour = date_hour;
    }

    public String getProcessStartDate() {
        return process_start_date;
    }

    public void setProcessStartDate(String process_start_date) {
        this.process_start_date = process_start_date;
    }

    public String getProcessEndDate() {
        return process_end_date;
    }

    public void setProcessEndDate(String process_end_date) {
        this.process_end_date = process_end_date;
    }

    public Integer getSentToVaricent() {
        return sent_to_varicent;
    }

    public void setSentToVaricent(Integer sent_to_varicent) {
        this.sent_to_varicent = sent_to_varicent;
    } 
}
