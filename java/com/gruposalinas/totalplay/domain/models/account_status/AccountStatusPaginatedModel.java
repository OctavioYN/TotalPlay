package com.gruposalinas.totalplay.domain.models.account_status;

import java.util.List;

public class AccountStatusPaginatedModel {

  private long total;
  private long pages;
  private List<AccountStatusModel> accountStatusModelList;

  public AccountStatusPaginatedModel (long total, long pages, List<AccountStatusModel> accountStatusModelList) {
    this.total = total;
    this.pages = pages;
    this.accountStatusModelList = accountStatusModelList;
  }

  public long getTotal () {
    return total;
  }

  public void setTotal (long total) {
    this.total = total;
  }

  public long getPages () {
    return pages;
  }

  public void setPages (long pages) {
    this.pages = pages;
  }

  public List<AccountStatusModel> getAccountStatusModelList () {
    return accountStatusModelList;
  }

  public void setAccountStatusModelList (List<AccountStatusModel> accountStatusModelList) {
    this.accountStatusModelList = accountStatusModelList;
  }
}
