package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.promotions.PromotionsModel;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsPaginatedModel;

public interface PromotionsRepository {
  PromotionsPaginatedModel getPromotions(String date, int skip, int limit);
  long deletePromotions(String date);
  List<PromotionsModel> getPromotionsByDate(String date);
}
