package com.gruposalinas.totalplay.domain.models.account_status;

import org.springframework.data.mongodb.core.mapping.Field;

public class AccountStatusOperationModel {
  @Field("numeroCuenta")
  private String numeroCuenta;

  @Field("idEstatus")
  private int idEstatus;
  
  @Field("fechaConsulta")
  private String fechaConsulta;

  public String getNumeroCuenta() {
    return numeroCuenta;
  }

  public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
  }

  public int getIdEstatus() {
    return idEstatus;
  }

  public void setIdEstatus(int idEstatus) {
    this.idEstatus = idEstatus;
  }

  public String getFechaConsulta() {
    return fechaConsulta;
  }

  public void setFechaConsulta(String fechaConsulta) {
    this.fechaConsulta = fechaConsulta;
  }
}
