package com.gruposalinas.totalplay.domain.models.promotions;

import org.springframework.data.mongodb.core.mapping.Field;

public class PromotionsOperationModel {
  @Field("empresa")
  private String empresa;

  @Field("numeroCuenta")
  private String numeroCuenta;
  
  @Field("plan")
  private String plan;
  
  @Field("nombreProducto")
  private String nombreProducto;
  
  @Field("descripcion")
  private String descripcion;
  
  @Field("tipoAccion")
  private String tipoAccion;
  
  @Field("precioNeto")
  private String precioNeto;
  
  @Field("precioBruto")
  private String precioBruto;
  
  @Field("cantidad")
  private int cantidad;
  
  @Field("fecha")
  private Fecha fecha;
  
  @Field("servicioEstatus")
  private String servicioEstatus;
  
  @Field("idProductoTipo")
  private String idProductoTipo;
  
  @Field("idProducto")
  private String idProducto;
  
  @Field("estatusProducto")
  private String estatusProducto;
  
  @Field("tipoServicio")
  private String tipoServicio;
  
  @Field("idPaquete")
  private int idPaquete;
  
  @Field("fechaConsulta")
  private String fechaConsulta;

  public static class Fecha {
    @Field("creacionProducto")
    private String creacionProducto;
    
    @Field("inicioCobro")
    private String inicioCobro;
    
    @Field("finCobro")
    private String finCobro;
    
    @Field("finCompra")
    private String finCompra;

    public String getCreacionProducto() {
      return creacionProducto;
    }

    public void setCreacionProducto(String creacionProducto) {
      this.creacionProducto = creacionProducto;
    }

    public String getInicioCobro() {
      return inicioCobro;
    }

    public void setInicioCobro(String inicioCobro) {
      this.inicioCobro = inicioCobro;
    }

    public String getFinCobro() {
      return finCobro;
    }

    public void setFinCobro(String finCobro) {
      this.finCobro = finCobro;
    }

    public String getFinCompra() {
      return finCompra;
    }

    public void setFinCompra(String finCompra) {
      this.finCompra = finCompra;
    }
  }

  public String getEmpresa() {
    return empresa;
  }

  public void setEmpresa(String empresa) {
    this.empresa = empresa;
  }

  public String getNumeroCuenta() {
    return numeroCuenta;
  }

  public void setNumeroCuenta(String numeroCuenta) {
    this.numeroCuenta = numeroCuenta;
  }

  public String getPlan() {
    return plan;
  }

  public void setPlan(String plan) {
    this.plan = plan;
  }

  public String getNombreProducto() {
    return nombreProducto;
  }

  public void setNombreProducto(String nombreProducto) {
    this.nombreProducto = nombreProducto;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public String getTipoAccion() {
    return tipoAccion;
  }

  public void setTipoAccion(String tipoAccion) {
    this.tipoAccion = tipoAccion;
  }

  public String getPrecioNeto() {
    return precioNeto;
  }

  public void setPrecioNeto(String precioNeto) {
    this.precioNeto = precioNeto;
  }

  public String getPrecioBruto() {
    return precioBruto;
  }

  public void setPrecioBruto(String precioBruto) {
    this.precioBruto = precioBruto;
  }

  public int getCantidad() {
    return cantidad;
  }

  public void setCantidad(int cantidad) {
    this.cantidad = cantidad;
  }

  public Fecha getFecha() {
    return fecha;
  }

  public void setFecha(Fecha fecha) {
    this.fecha = fecha;
  }

  public String getServicioEstatus() {
    return servicioEstatus;
  }

  public void setServicioEstatus(String servicioEstatus) {
    this.servicioEstatus = servicioEstatus;
  }

  public String getIdProductoTipo() {
    return idProductoTipo;
  }

  public void setIdProductoTipo(String idProductoTipo) {
    this.idProductoTipo = idProductoTipo;
  }

  public String getIdProducto() {
    return idProducto;
  }

  public void setIdProducto(String idProducto) {
    this.idProducto = idProducto;
  }

  public String getEstatusProducto() {
    return estatusProducto;
  }

  public void setEstatusProducto(String estatusProducto) {
    this.estatusProducto = estatusProducto;
  }

  public String getTipoServicio() {
    return tipoServicio;
  }

  public void setTipoServicio(String tipoServicio) {
    this.tipoServicio = tipoServicio;
  }

  public int getIdPaquete() {
    return idPaquete;
  }

  public void setIdPaquete(int idPaquete) {
    this.idPaquete = idPaquete;
  }

  public String getFechaConsulta() {
    return fechaConsulta;
  }

  public void setFechaConsulta(String fechaConsulta) {
    this.fechaConsulta = fechaConsulta;
  }
}
