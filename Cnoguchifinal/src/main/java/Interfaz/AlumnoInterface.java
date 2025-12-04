package Interfaz;

import java.util.List;

import Entidades.Alumno;
import Entidades.Matricula;


public interface AlumnoInterface {

	  public List<Alumno> listarAlumnos();
	  public int eliminarAlumno(int id);
	  public int   actualizarAlumno(Alumno producto); 
}
