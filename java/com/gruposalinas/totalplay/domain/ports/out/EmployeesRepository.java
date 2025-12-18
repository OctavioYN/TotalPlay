package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.employees.EmployeesModel;
import com.gruposalinas.totalplay.domain.models.employees.EmployeesPaginatedModel;

public interface EmployeesRepository {
  EmployeesPaginatedModel getEmployees(String date, int skip, int limit);
  long deleteEmployees(String date);
  List<EmployeesModel> getEmployeesByDate(String date);
}
