package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterPaginatedModel;

public interface CostCenterRepository {
    CostCenterPaginatedModel getCostCenter(String date, int skip, int limit);
    long deleteCostCenter(String date);
    List<CostCenterModel> getCostCenterByDate(String date);
}
