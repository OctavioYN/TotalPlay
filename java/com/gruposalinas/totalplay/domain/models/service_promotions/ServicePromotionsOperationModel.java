package com.gruposalinas.totalplay.domain.models.service_promotions;

import org.springframework.data.mongodb.core.mapping.Field;

public class ServicePromotionsOperationModel {
  @Field("idPromocion")
  private String idPromocion;

  @Field("idServicio")
  private String idServicio;
  
  @Field("descripcionEstatus")
  private String descripcionEstatus;
  
  @Field("tipoPromocion")
  private String tipoPromocion;
  
  @Field("fechaConsulta")
  private String fechaConsulta;

  public String getIdPromocion() {
    return idPromocion;
  }

  public void setIdPromocion(String idPromocion) {
    this.idPromocion = idPromocion;
  }

  public String getIdServicio() {
    return idServicio;
  }

  public void setIdServicio(String idServicio) {
    this.idServicio = idServicio;
  }

  public String getDescripcionEstatus() {
    return descripcionEstatus;
  }

  public void setDescripcionEstatus(String descripcionEstatus) {
    this.descripcionEstatus = descripcionEstatus;
  }

  public String getTipoPromocion() {
    return tipoPromocion;
  }

  public void setTipoPromocion(String tipoPromocion) {
    this.tipoPromocion = tipoPromocion;
  }

  public String getFechaConsulta() {
    return fechaConsulta;
  }

  public void setFechaConsulta(String fechaConsulta) {
    this.fechaConsulta = fechaConsulta;
  }
}
