package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusPaginatedModel;

public interface AccountStatusRepository {
  AccountStatusPaginatedModel getAccountStatus(String date, int skip, int limit);
  long deleteAccountStatus(String date);
  List<AccountStatusModel> getAccountStatusByDate(String date);
}
