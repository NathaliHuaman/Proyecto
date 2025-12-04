package Entidades;

import java.sql.Date; // Importante: usa java.sql.Date

public class Alumno {
    private int idAlumno;
    private String nombres;
    private String apellidos;
    private Date fechaNacimiento; // Tu formulario usa 'fechaNac'
    private String dni;
    private int idApoderado; // Para enlazarlo al apoderado pe sano
    
	public Alumno(int idAlumno, String nombres, String apellidos, Date fechaNacimiento, String dni, int idApoderado) {
		super();
		this.idAlumno = idAlumno;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.fechaNacimiento = fechaNacimiento;
		this.dni = dni;
		this.idApoderado = idApoderado;
	}
	
	public Alumno() {
    	super();
    }
	
	
	public int getIdAlumno() {
		return idAlumno;
	}
	public void setIdAlumno(int idAlumno) {
		this.idAlumno = idAlumno;
	}
	public String getNombres() {
		return nombres;
	}
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public int getIdApoderado() {
		return idApoderado;
	}
	public void setIdApoderado(int idApoderado) {
		this.idApoderado = idApoderado;
	}
    
    
    
    
   
}