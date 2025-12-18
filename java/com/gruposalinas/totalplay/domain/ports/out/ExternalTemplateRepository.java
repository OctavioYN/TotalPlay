package com.gruposalinas.totalplay.domain.ports.out;

import java.util.List;

import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplateModel;
import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplatePaginatedModel;

public interface ExternalTemplateRepository {
  ExternalTemplatePaginatedModel getExternalTemplate(String date, int skip, int limit);
  long deleteExternalTemplate(String date);
  List<ExternalTemplateModel> getExternalTemplateByDate(String date);
}
