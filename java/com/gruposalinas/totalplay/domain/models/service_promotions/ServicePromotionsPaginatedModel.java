package com.gruposalinas.totalplay.domain.models.service_promotions;

import java.util.List;

public class ServicePromotionsPaginatedModel {
  private long total;
  private long pages;
  private List<ServicePromotionsModel> servicePromotionsModels;

  public ServicePromotionsPaginatedModel(long total, long pages, List<ServicePromotionsModel> servicePromotionsModels) {
    this.total = total;
    this.pages = pages;
    this.servicePromotionsModels = servicePromotionsModels;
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

  public List<ServicePromotionsModel> getServicePromotionsModels() {
    return servicePromotionsModels;
  }

  public void setServicePromotionsModels(List<ServicePromotionsModel> servicePromotionsModels) {
    this.servicePromotionsModels = servicePromotionsModels;
  }
}
