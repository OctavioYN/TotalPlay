package com.gruposalinas.totalplay.domain.models.external_template;

import org.springframework.data.mongodb.core.mapping.Field;

public class ExternalTemplateOperationModel {
  @Field("idEmpleadoAnterior")
  private String idEmpleadoAnterior;

  @Field("idEmpleado")
  private String idEmpleado;
  
  @Field("idPosicionEmpleado")
  private String idPosicionEmpleado;
  
  @Field("nombreCompleto")
  private String nombreCompleto;
  
  @Field("nombrePosicion")
  private String nombrePosicion;
  
  @Field("fechaIngreso")
  private String fechaIngreso;
  
  @Field("numeroCentroCosto")
  private String numeroCentroCosto;
  
  @Field("nombreCentroCosto")
  private String nombreCentroCosto;
  
  @Field("tipoNomina")
  private String tipoNomina;
  
  @Field("nombreDepartamento")
  private String nombreDepartamento;
  
  @Field("idFuncionEmpleado")
  private String idFuncionEmpleado;
  
  @Field("nombreSociedad")
  private String nombreSociedad;
  
  @Field("fechaConsulta")
  private String fechaConsulta;

  public String getIdEmpleadoAnterior () {
    return idEmpleadoAnterior;
  }

  public void setIdEmpleadoAnterior (String idEmpleadoAnterior) {
    this.idEmpleadoAnterior = idEmpleadoAnterior;
  }

  public String getIdEmpleado () {
    return idEmpleado;
  }

  public void setIdEmpleado (String idEmpleado) {
    this.idEmpleado = idEmpleado;
  }

  public String getIdPosicionEmpleado () {
    return idPosicionEmpleado;
  }

  public void setIdPosicionEmpleado (String idPosicionEmpleado) {
    this.idPosicionEmpleado = idPosicionEmpleado;
  }

  public String getNombreCompleto () {
    return nombreCompleto;
  }

  public void setNombreCompleto (String nombreCompleto) {
    this.nombreCompleto = nombreCompleto;
  }

  public String getNombrePosicion () {
    return nombrePosicion;
  }

  public void setNombrePosicion (String nombrePosicion) {
    this.nombrePosicion = nombrePosicion;
  }

  public String getFechaIngreso () {
    return fechaIngreso;
  }

  public void setFechaIngreso (String fechaIngreso) {
    this.fechaIngreso = fechaIngreso;
  }

  public String getNumeroCentroCosto () {
    return numeroCentroCosto;
  }

  public void setNumeroCentroCosto (String numeroCentroCosto) {
    this.numeroCentroCosto = numeroCentroCosto;
  }

  public String getNombreCentroCosto () {
    return nombreCentroCosto;
  }

  public void setNombreCentroCosto (String nombreCentroCosto) {
    this.nombreCentroCosto = nombreCentroCosto;
  }

  public String getTipoNomina () {
    return tipoNomina;
  }

  public void setTipoNomina (String tipoNomina) {
    this.tipoNomina = tipoNomina;
  }

  public String getNombreDepartamento () {
    return nombreDepartamento;
  }

  public void setNombreDepartamento (String nombreDepartamento) {
    this.nombreDepartamento = nombreDepartamento;
  }

  public String getIdFuncionEmpleado () {
    return idFuncionEmpleado;
  }

  public void setIdFuncionEmpleado (String idFuncionEmpleado) {
    this.idFuncionEmpleado = idFuncionEmpleado;
  }

  public String getNombreSociedad () {
    return nombreSociedad;
  }

  public void setNombreSociedad (String nombreSociedad) {
    this.nombreSociedad = nombreSociedad;
  }

  public String getFechaConsulta () {
    return fechaConsulta;
  }

  public void setFechaConsulta (String fechaConsulta) {
    this.fechaConsulta = fechaConsulta;
  }
}
