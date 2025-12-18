package com.gruposalinas.totalplay.domain.models.sales_complement;

import java.util.List;

public class SalesComplementPaginatedModel {
  private long total;
  private long pages;
  private List<SalesComplementModel> salesComplement;

  public SalesComplementPaginatedModel(long total, long pages, List<SalesComplementModel> salesComplement) {
    this.total = total;
    this.pages = pages;
    this.salesComplement = salesComplement;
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

  public List<SalesComplementModel> getSalesComplement() {
    return salesComplement;
  }

  public void setSalesComplement(List<SalesComplementModel> salesComplement) {
    this.salesComplement = salesComplement;
  }
}
