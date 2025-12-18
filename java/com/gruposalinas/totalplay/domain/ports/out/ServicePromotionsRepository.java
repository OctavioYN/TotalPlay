package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsPaginatedModel;

public interface ServicePromotionsRepository {
  ServicePromotionsPaginatedModel getServicePromotions(String date, int skip, int limit);
  List<ServicePromotionsModel> getServicePromotionsByDate(String date);
  long deleteServicePromotions(String date);
}
