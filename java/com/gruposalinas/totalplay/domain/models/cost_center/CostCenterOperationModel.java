package com.gruposalinas.totalplay.domain.models.cost_center;

import org.springframework.data.mongodb.core.mapping.Field;

public class CostCenterOperationModel {
    @Field("numeroCentroCosto")
    private int cost_center_number;

    @Field("distrito")
    private String district;

    @Field("region")
    private String region;

    @Field("plaza")
    private String plaza;

    public int getCostCenterNumber() {
        return cost_center_number;
    }

    public void setCostCenterNumber(int cost_center_number) {
        this.cost_center_number = cost_center_number;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getPlaza() {
        return plaza;
    }

    public void setPlaza(String plaza) {
        this.plaza = plaza;
    }
}
