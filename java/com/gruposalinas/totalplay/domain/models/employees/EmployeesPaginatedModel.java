package com.gruposalinas.totalplay.domain.models.employees;

import java.util.List;

public class EmployeesPaginatedModel {

  private long total;
  private long pages;
  private List<EmployeesModel> employees;

  public EmployeesPaginatedModel(long total, long pages, List<EmployeesModel> employees) {
    this.total = total;
    this.pages = pages;
    this.employees = employees;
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

  public List<EmployeesModel> getEmployees() {
    return employees;
  }

  public void setEmployees(List<EmployeesModel> employees) {
    this.employees = employees;
  }
}
