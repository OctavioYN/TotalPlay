package com.gruposalinas.totalplay.domain.models.employees;

import org.springframework.data.mongodb.core.mapping.Field;

public class EmployeesOperationModel {
  @Field("numeroEmpleado")
  private String numeroEmpleado;

  @Field("nombreEmpleado")
  private String nombreEmpleado;
  
  @Field("idFuncionSap")
  private int idFuncionSap;
  
  @Field("nombrePuesto")
  private String nombrePuesto;
  
  @Field("empleadoActivo")
  private Boolean empleadoActivo;
  
  @Field("fechaIngreso")
  private String fechaIngreso;
  
  @Field("nombreSubdivision")
  private String nombreSubdivision;
  
  @Field("tipoConsulta")
  private String tipoConsulta;
  
  @Field("fechaModificacion")
  private String fechaModificacion;
  
  @Field("nombreOrdenador")
  private String nombreOrdenador;
  
  @Field("idTipoEsquema")
  private int idTipoEsquema;
  
  @Field("numeroCentroCosto")
  private String numeroCentroCosto;
  
  @Field("calificacion")
  private int calificacion;
  
  @Field("periodoPago")
  private int periodoPago;
  
  @Field("fechaConsulta")
  private String fechaConsulta;

  public String getNumeroEmpleado() {
    return numeroEmpleado;
  }

  public void setNumeroEmpleado(String numeroEmpleado) {
    this.numeroEmpleado = numeroEmpleado;
  }

  public String getNombreEmpleado() {
    return nombreEmpleado;
  }

  public void setNombreEmpleado(String nombreEmpleado) {
    this.nombreEmpleado = nombreEmpleado;
  }

  public int getIdFuncionSap() {
    return idFuncionSap;
  }

  public void setIdFuncionSap(int idFuncionSap) {
    this.idFuncionSap = idFuncionSap;
  }

  public String getNombrePuesto() {
    return nombrePuesto;
  }

  public void setNombrePuesto(String nombrePuesto) {
    this.nombrePuesto = nombrePuesto;
  }

  public Boolean getEmpleadoActivo() {
    return empleadoActivo;
  }

  public void setEmpleadoActivo(Boolean empleadoActivo) {
    this.empleadoActivo = empleadoActivo;
  }

  public String getFechaIngreso() {
    return fechaIngreso;
  }

  public void setFechaIngreso(String fechaIngreso) {
    this.fechaIngreso = fechaIngreso;
  }

  public String getNombreSubdivision() {
    return nombreSubdivision;
  }

  public void setNombreSubdivision(String nombreSubdivision) {
    this.nombreSubdivision = nombreSubdivision;
  }

  public String getTipoConsulta() {
    return tipoConsulta;
  }

  public void setTipoConsulta(String tipoConsulta) {
    this.tipoConsulta = tipoConsulta;
  }

  public String getFechaModificacion() {
    return fechaModificacion;
  }

  public void setFechaModificacion(String fechaModificacion) {
    this.fechaModificacion = fechaModificacion;
  }

  public String getNombreOrdenador() {
    return nombreOrdenador;
  }

  public void setNombreOrdenador(String nombreOrdenador) {
    this.nombreOrdenador = nombreOrdenador;
  }

  public int getIdTipoEsquema() {
    return idTipoEsquema;
  }

  public void setIdTipoEsquema(int idTipoEsquema) {
    this.idTipoEsquema = idTipoEsquema;
  }

  public String getNumeroCentroCosto() {
    return numeroCentroCosto;
  }

  public void setNumeroCentroCosto(String numeroCentroCosto) {
    this.numeroCentroCosto = numeroCentroCosto;
  }

  public int getCalificacion() {
    return calificacion;
  }

  public void setCalificacion(int calificacion) {
    this.calificacion = calificacion;
  }

  public int getPeriodoPago() {
    return periodoPago;
  }

  public void setPeriodoPago(int periodoPago) {
    this.periodoPago = periodoPago;
  }

  public String getFechaConsulta() {
    return fechaConsulta;
  }

  public void setFechaConsulta(String fechaConsulta) {
    this.fechaConsulta = fechaConsulta;
  }
}
