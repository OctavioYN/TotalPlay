package com.gruposalinas.totalplay.domain.models.payments;

import org.springframework.data.mongodb.core.mapping.Field;

public class PaymentsOperationModel {
  @Field("numeroCuenta")
  private String numero_cuenta;

  @Field("fechaHoraPago")
  private String fecha_hora_pago;
  
  @Field("saldo")
  private String saldo;
  
  @Field("montoPago")
  private String monto_pago;
  
  @Field("fechaHoraActivacion")
  private String fecha_hora_activacion;
  
  @Field("estatus")
  private String status;
  
  @Field("fechaConsulta")
  private String fecha_consulta;

  public String getNumeroCuenta() {
    return numero_cuenta;
  }

  public void setNumeroCuenta(String numero_cuenta) {
    this.numero_cuenta = numero_cuenta;
  }

  public String getFechaHoraPago() {
    return fecha_hora_pago;
  }

  public void setFechaHoraPago(String fecha_hora_pago) {
    this.fecha_hora_pago = fecha_hora_pago;
  }

  public String getSaldo() {
    return saldo;
  }

  public void setSaldo(String saldo) {
    this.saldo = saldo;
  }

  public String getMontoPago() {
    return monto_pago;
  }

  public void setMontoPago(String monto_pago) {
    this.monto_pago = monto_pago;
  }

  public String getFechaHoraActivacion() {
    return fecha_hora_activacion;
  }

  public void setFechaHoraActivacion(String fecha_hora_activacion) {
    this.fecha_hora_activacion = fecha_hora_activacion;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public String getFechaConsulta() {
    return fecha_consulta;
  }

  public void setFechaConsulta(String fecha_consulta) {
    this.fecha_consulta = fecha_consulta;
  }
}
