package Entidades;

public class Matricula {

    private int idMatricula;
    private int idAlumno;
    private int idApoderado;
    private double pagoTotal;
    private String tipoPago;
    private String direccion;
    private String observacion;
    private String tipoDescuento;
    private String tipoExcepcion;
    
    
	public Matricula(int idMatricula, int idAlumno, int idApoderado, double pagoTotal, String tipoPago,
			String direccion, String observacion, String tipoDescuento, String tipoExcepcion) {
		super();
		this.idMatricula = idMatricula;
		this.idAlumno = idAlumno;
		this.idApoderado = idApoderado;
		this.pagoTotal = pagoTotal;
		this.tipoPago = tipoPago;
		this.direccion = direccion;
		this.observacion = observacion;
		this.tipoDescuento = tipoDescuento;
		this.tipoExcepcion = tipoExcepcion;
	}
	public Matricula() {
    	super();
    }

	public int getIdMatricula() {
		return idMatricula;
	}


	public void setIdMatricula(int idMatricula) {
		this.idMatricula = idMatricula;
	}


	public int getIdAlumno() {
		return idAlumno;
	}


	public void setIdAlumno(int idAlumno) {
		this.idAlumno = idAlumno;
	}


	public int getIdApoderado() {
		return idApoderado;
	}


	public void setIdApoderado(int idApoderado) {
		this.idApoderado = idApoderado;
	}


	public double getPagoTotal() {
		return pagoTotal;
	}


	public void setPagoTotal(double pagoTotal) {
		this.pagoTotal = pagoTotal;
	}


	public String getTipoPago() {
		return tipoPago;
	}


	public void setTipoPago(String tipoPago) {
		this.tipoPago = tipoPago;
	}


	public String getDireccion() {
		return direccion;
	}


	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}


	public String getObservacion() {
		return observacion;
	}


	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}


	public String getTipoDescuento() {
		return tipoDescuento;
	}


	public void setTipoDescuento(String tipoDescuento) {
		this.tipoDescuento = tipoDescuento;
	}


	public String getTipoExcepcion() {
		return tipoExcepcion;
	}


	public void setTipoExcepcion(String tipoExcepcion) {
		this.tipoExcepcion = tipoExcepcion;
	}
    
    

    
}
