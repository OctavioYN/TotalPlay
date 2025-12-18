package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementModel;
import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementPaginatedModel;

public interface SalesComplementRepository {
  SalesComplementPaginatedModel getSalesComplement(String date, int skip, int limit);
  long deleteSalesComplement(String date);
  List<SalesComplementModel> getSalesComplementByDate(String date);
}
