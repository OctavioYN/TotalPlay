package com.gruposalinas.totalplay.domain.models.sales;

import org.springframework.data.mongodb.core.mapping.Field;

public class SalesOperationModel {
  @Field("idEmpresa")
  private String idEmpresa;
  
  @Field("numeroFolio")
  private String numeroFolio;
  
  @Field("numeroCuenta")
  private String numeroCuenta;
  
  @Field("numeroVendedor")
  private String numeroVendedor;
  
  @Field("idPaquete")
  private String idPaquete;
  
  @Field("numeroAdicional")
  private String numeroAdicional;
  
  @Field("nombrePaquete")
  private String nombrePaquete;
  
  @Field("numeroCliente")
  private String numeroCliente;
  
  @Field("nombreCliente")
  private String nombreCliente;
  
  @Field("fecha")
  private Fecha fecha;
  
  @Field("idTipoServicio")
  private int idTipoServicio;
  
  @Field("idEstatusCliente")
  private int idEstatusCliente;
  
  @Field("idTipoPago")
  private int idTipoPago;
  
  @Field("nombreUsuarioCarga")
  private String nombreUsuarioCarga;
  
  @Field("numeroAnioConsulta")
  private int numeroAnioConsulta;
  
  @Field("numeroMesConsulta")
  private int numeroMesConsulta;
  
  @Field("numeroSemanaConsulta")
  private int numeroSemanaConsulta;
  
  @Field("idComision")
  private int idComision;
  
  @Field("idTipoPagoAnterior")
  private int idTipoPagoAnterior;
  
  @Field("idReglaAplicada")
  private int idReglaAplicada;
  
  @Field("idAuxiliar")
  private int idAuxiliar;
  
  @Field("tipoPromocion")
  private String tipoPromocion;
  
  @Field("codigoEmbajador")
  private String codigoEmbajador;
  
  @Field("canalVenta")
  private String canalVenta;
  
  @Field("canalReferido")
  private String canalReferido;

  public static class Fecha {
    @Field("contratacion")
    private String contratacion;
    
    @Field("activacion")
    private String activacion;
    
    @Field("operacion")
    private String operacion;
    
    @Field("consulta")
    private String consulta;

    public String getContratacion() {
      return contratacion;
    }

    public void setContratacion(String contratacion) {
      this.contratacion = contratacion;
    }

    public String getActivacion() {
      return activacion;
    }

    public void setActivacion(String activacion) {
      this.activacion = activacion;
    }

    public String getOperacion() {
      return operacion;
    }

    public void setOperacion(String operacion) {
      this.operacion = operacion;
    }

    public String getConsulta() {
      return consulta;
    }

    public void setConsulta(String consulta) {
      this.consulta = consulta;
    }
  }

  public String getIdEmpresa() {
    return idEmpresa;
  }

  public void setIdEmpresa(String idEmpresa) {
    this.idEmpresa = idEmpresa;
  }

  public String getNumeroFolio() {
    return numeroFolio;
  }

  public void setNumeroFolio(String numeroFolio) {
    this.numeroFolio = numeroFolio;
  }

  public String getNumeroCuenta() {
    return numeroCuenta;
  }

  public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
  }

  public String getNumeroVendedor() {
    return numeroVendedor;
  }

  public void setNumeroVendedor(String numeroVendedor) {
    this.numeroVendedor = numeroVendedor;
  }

  public String getIdPaquete() {
    return idPaquete;
  }

  public void setIdPaquete(String idPaquete) {
    this.idPaquete = idPaquete;
  }

  public String getNumeroAdicional() {
    return numeroAdicional;
  }

  public void setNumeroAdicional(String numeroAdicional) {
    this.numeroAdicional = numeroAdicional;
  }

  public String getNombrePaquete() {
    return nombrePaquete;
  }

  public void setNombrePaquete(String nombrePaquete) {
    this.nombrePaquete = nombrePaquete;
  }

  public String getNumeroCliente() {
    return numeroCliente;
  }

  public void setNumeroCliente(String numeroCliente) {
    this.numeroCliente = numeroCliente;
  }

  public String getNombreCliente() {
    return nombreCliente;
  }

  public void setNombreCliente(String nombreCliente) {
    this.nombreCliente = nombreCliente;
  }

  public Fecha getFecha() {
    return fecha;
  }

  public void setFecha(Fecha fecha) {
    this.fecha = fecha;
  }

  public int getIdTipoServicio() {
    return idTipoServicio;
  }

  public void setIdTipoServicio(int idTipoServicio) {
    this.idTipoServicio = idTipoServicio;
  }

  public int getIdEstatusCliente() {
    return idEstatusCliente;
  }

  public void setIdEstatusCliente(int idEstatusCliente) {
    this.idEstatusCliente = idEstatusCliente;
  }

  public int getIdTipoPago() {
    return idTipoPago;
  }

  public void setIdTipoPago(int idTipoPago) {
    this.idTipoPago = idTipoPago;
  }

  public String getNombreUsuarioCarga() {
    return nombreUsuarioCarga;
  }

  public void setNombreUsuarioCarga(String nombreUsuarioCarga) {
    this.nombreUsuarioCarga = nombreUsuarioCarga;
  }

  public int getNumeroAnioConsulta() {
    return numeroAnioConsulta;
  }

  public void setNumeroAnioConsulta(int numeroAnioConsulta) {
    this.numeroAnioConsulta = numeroAnioConsulta;
  }

  public int getNumeroMesConsulta() {
    return numeroMesConsulta;
  }

  public void setNumeroMesConsulta(int numeroMesConsulta) {
    this.numeroMesConsulta = numeroMesConsulta;
  }

  public int getNumeroSemanaConsulta() {
    return numeroSemanaConsulta;
  }

  public void setNumeroSemanaConsulta(int numeroSemanaConsulta) {
    this.numeroSemanaConsulta = numeroSemanaConsulta;
  }

  public int getIdComision() {
    return idComision;
  }

  public void setIdComision(int idComision) {
    this.idComision = idComision;
  }

  public int getIdTipoPagoAnterior() {
    return idTipoPagoAnterior;
  }

  public void setIdTipoPagoAnterior(int idTipoPagoAnterior) {
    this.idTipoPagoAnterior = idTipoPagoAnterior;
  }

  public int getIdReglaAplicada() {
    return idReglaAplicada;
  }

  public void setIdReglaAplicada(int idReglaAplicada) {
    this.idReglaAplicada = idReglaAplicada;
  }

  public int getIdAuxiliar() {
    return idAuxiliar;
  }

  public void setIdAuxiliar(int idAuxiliar) {
    this.idAuxiliar = idAuxiliar;
  }

  public String getTipoPromocion() {
    return tipoPromocion;
  }

  public void setTipoPromocion(String tipoPromocion) {
    this.tipoPromocion = tipoPromocion;
  }

  public String getCodigoEmbajador() {
    return codigoEmbajador;
  }

  public void setCodigoEmbajador(String codigoEmbajador) {
    this.codigoEmbajador = codigoEmbajador;
  }

  public String getCanalVenta() {
    return canalVenta;
  }

  public void setCanalVenta(String canalVenta) {
    this.canalVenta = canalVenta;
  }

  public String getCanalReferido() {
    return canalReferido;
  }

  public void setCanalReferido(String canalReferido) {
    this.canalReferido = canalReferido;
  }
}
