package com.gruposalinas.totalplay.domain.models.sales_complement;

import org.springframework.data.mongodb.core.mapping.Field;

public class SalesComplementOperationModel {
  @Field("numeroCuenta")
  private String numeroCuenta;
  
  @Field("canalCliente")
  private String canalCliente;
  
  @Field("subcanalCliente")
  private String subcanalCliente;
  
  @Field("distrito")
  private String distrito;
  
  @Field("distritoPlaza")
  private String distritoPlaza;
  
  @Field("sitioCluster")
  private String sitioCluster;
  
  @Field("sitioPlaza")
  private String sitioPlaza;
  
  @Field("sitioRegion")
  private String sitioRegion;
  
  @Field("sitioDelegacionMunicipio")
  private String sitioDelegacionMunicipio;
  
  @Field("numeroSemanaConsulta")
  private int numeroSemanaConsulta;
  
  @Field("numeroMesConsulta")
  private int numeroMesConsulta;
  
  @Field("numeroAnioConsulta")
  private int numeroAnioConsulta;
  
  @Field("fechaConsulta")
  private String fechaConsulta;

  public String getNumeroCuenta() {
    return numeroCuenta;
  }

  public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
  }

  public String getCanalCliente() {
    return canalCliente;
  }

  public void setCanalCliente(String canalCliente) {
    this.canalCliente = canalCliente;
  }

  public String getSubcanalCliente() {
    return subcanalCliente;
  }

  public void setSubcanalCliente(String subcanalCliente) {
    this.subcanalCliente = subcanalCliente;
  }

  public String getDistrito() {
    return distrito;
  }

  public void setDistrito(String distrito) {
    this.distrito = distrito;
  }

  public String getDistritoPlaza() {
    return distritoPlaza;
  }

  public void setDistritoPlaza(String distritoPlaza) {
    this.distritoPlaza = distritoPlaza;
  }

  public String getSitioCluster() {
    return sitioCluster;
  }

  public void setSitioCluster(String sitioCluster) {
    this.sitioCluster = sitioCluster;
  }

  public String getSitioPlaza() {
    return sitioPlaza;
  }

  public void setSitioPlaza(String sitioPlaza) {
    this.sitioPlaza = sitioPlaza;
  }

  public String getSitioRegion() {
    return sitioRegion;
  }

  public void setSitioRegion(String sitioRegion) {
    this.sitioRegion = sitioRegion;
  }

  public String getSitioDelegacionMunicipio() {
    return sitioDelegacionMunicipio;
  }

  public void setSitioDelegacionMunicipio(String sitioDelegacionMunicipio) {
    this.sitioDelegacionMunicipio = sitioDelegacionMunicipio;
  }

  public int getNumeroSemanaConsulta() {
    return numeroSemanaConsulta;
  }

  public void setNumeroSemanaConsulta(int numeroSemanaConsulta) {
    this.numeroSemanaConsulta = numeroSemanaConsulta;
  }

  public int getNumeroMesConsulta() {
    return numeroMesConsulta;
  }

  public void setNumeroMesConsulta(int numeroMesConsulta) {
    this.numeroMesConsulta = numeroMesConsulta;
  }

  public int getNumeroAnioConsulta() {
    return numeroAnioConsulta;
  }

  public void setNumeroAnioConsulta(int numeroAnioConsulta) {
    this.numeroAnioConsulta = numeroAnioConsulta;
  }

  public String getFechaConsulta() {
    return fechaConsulta;
  }

  public void setFechaConsulta(String fechaConsulta) {
    this.fechaConsulta = fechaConsulta;
  }
}
