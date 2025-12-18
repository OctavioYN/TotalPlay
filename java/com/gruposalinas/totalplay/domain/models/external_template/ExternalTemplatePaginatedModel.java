package com.gruposalinas.totalplay.domain.models.external_template;

import java.util.List;

public class ExternalTemplatePaginatedModel {
  private long total;
  private long pages;
  private List<ExternalTemplateModel>  externalTemplate;

  public ExternalTemplatePaginatedModel(long total, long pages, List<ExternalTemplateModel> externalTemplate) {
    this.total = total;
    this.pages = pages;
    this.externalTemplate = externalTemplate;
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

  public List<ExternalTemplateModel> getexternalTemplate() {
    return externalTemplate;
  }

  public void setexternalTemplate(List<ExternalTemplateModel> externalTemplate) {
    this.externalTemplate = externalTemplate;
  }
}
