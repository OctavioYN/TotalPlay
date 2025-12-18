package com.gruposalinas.totalplay.domain.models.sales;

import java.util.List;

public class SalesPaginatedModel {
  private long total;
  private long pages;
  private List<SalesModel> salesModels;

  public SalesPaginatedModel(long total, long pages, List<SalesModel> salesModels) {
    this.total = total;
    this.pages = pages;
    this.salesModels = salesModels;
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

  public List<SalesModel> getSalesModels() {
    return salesModels;
  }

  public void setSalesModels(List<SalesModel> salesModels) {
    this.salesModels = salesModels;
  }
}
