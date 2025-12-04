package Entidades;

public class Apoderado {
    private int idApoderado;
    private String nombres;
    private String telefono;
    private String email;
    private String dni;
    
    public Apoderado(int idApoderado, String nombres, String telefono, String email, String dni) {
		super();
		this.idApoderado = idApoderado;
		this.nombres = nombres;
		this.telefono = telefono;
		this.email = email;
		this.dni = dni;
	}
    
    public Apoderado() {
    	super();
    }

	public int getIdApoderado() {
		return idApoderado;
	}

	public void setIdApoderado(int idApoderado) {
		this.idApoderado = idApoderado;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}
    
    
    
	
}