package com.gruposalinas.totalplay.domain.models.cost_center;

import java.util.List;

public class CostCenterPaginatedModel {
    private long total;
    private long pages;
    private List<CostCenterModel> costCenters;

  public CostCenterPaginatedModel(long total, long pages, List<CostCenterModel> costCenters) {
    this.total = total;
    this.pages = pages;
    this.costCenters = costCenters;
  }

  public long getTotal() {
    return total;
  }

  public void setTotal(long total) {
    this.total = total;
  }

  public long getPages() {
    return pages;
  }

  public void setPages(long pages) {
    this.pages = pages;
  }

  public List<CostCenterModel> getCostCenters() {
    return costCenters;
  }

  public void setCostCenters(List<CostCenterModel> costCenters) {
    this.costCenters = costCenters;
  }
}
