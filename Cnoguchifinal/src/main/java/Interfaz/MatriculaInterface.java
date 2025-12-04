package Interfaz;

import java.util.List;
import Entidades.Matricula;

public interface MatriculaInterface {

    public int registrarMatricula(Matricula matricula);
    public List<Matricula> listarMatriculas();
    public int eliminarMatricula(int id);
    public Matricula obtenerPorId(int id);
}
