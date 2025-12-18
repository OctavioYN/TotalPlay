package com.gruposalinas.totalplay.domain.models.promotions;

import java.util.List;

public class PromotionsPaginatedModel {
  private long total;
  private long pages;
  private List<PromotionsModel> promotionsModels;

  public PromotionsPaginatedModel(long total, long pages, List<PromotionsModel> promotionsModels) {
    this.total = total;
    this.pages = pages;
    this.promotionsModels = promotionsModels;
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

  public List<PromotionsModel> getPromotionsModels() {
    return promotionsModels;
  }

  public void setPromotionsModels(List<PromotionsModel> promotionsModels) {
    this.promotionsModels = promotionsModels;
  }
}
