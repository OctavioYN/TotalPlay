package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.sales.SalesModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesPaginatedModel;

public interface SalesRespository {
  SalesPaginatedModel getSales(String date, int skip, int limit);
  long deleteSales(String date);
  List<SalesModel> getSalesByDate(String date);
}
