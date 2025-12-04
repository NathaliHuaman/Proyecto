package Entidades;

import java.sql.Date;

public class Mensualidad {

    private int idMensualidad;
    private int idMatricula;
    private String mes;
    private double monto;
    private String estado;
    private Date fechaPago;

    
    public Mensualidad() {
    }

    
    public int getIdMensualidad() {
        return idMensualidad;
    }
    public void setIdMensualidad(int idMensualidad) {
        this.idMensualidad = idMensualidad;
    }
    public int getIdMatricula() {
        return idMatricula;
    }
    public void setIdMatricula(int idMatricula) {
        this.idMatricula = idMatricula;
    }
    public String getMes() {
        return mes;
    }
    public void setMes(String mes) {
        this.mes = mes;
    }
    public double getMonto() {
        return monto;
    }
    public void setMonto(double monto) {
        this.monto = monto;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public Date getFechaPago() {
        return fechaPago;
    }
    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }
}