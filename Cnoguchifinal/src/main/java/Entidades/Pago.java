package Entidades;

import java.sql.Timestamp;

public class Pago {
    private int idPago;
    private Timestamp fecha;
    private double monto;
    private String medioPago;
    private String nroComprobante;
    private int idAlumno;

    public Pago() {} //construc vacío 
    
    //c. completo
    public Pago(int idPago, Timestamp fecha, double monto, String medioPago, String nroComprobante, int idAlumno) {
        this.idPago = idPago;
        this.fecha = fecha;
        this.monto = monto;
        this.medioPago = medioPago;
        this.nroComprobante = nroComprobante;
        this.idAlumno = idAlumno;
    }

    //get y set - ej get cuánto es el monto ; set poner el monto:
    
    //return devuelve el valoe guardado en el campo isPago
    public int getIdPago() { return idPago; } 
    //en el campo idPago se guarda el valor que se asignó a idPago derecha
    public void setIdPago(int idPago) { this.idPago = idPago; } 
     
    public Timestamp getFecha() { return fecha; }
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public String getMedioPago() { return medioPago; }
    public void setMedioPago(String medioPago) { this.medioPago = medioPago; }

    public String getNroComprobante() { return nroComprobante; }
    public void setNroComprobante(String nroComprobante) { this.nroComprobante = nroComprobante; }

    public int getIdAlumno() { return idAlumno; }
    public void setIdAlumno(int idAlumno) { this.idAlumno = idAlumno; }
}