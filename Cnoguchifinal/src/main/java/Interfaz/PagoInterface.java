package Interfaz;

import java.util.List;
import Entidades.Pago;

//no dice cómo, sino qué 

public interface PagoInterface {
    int registrar(Pago p);
    int actualizar(Pago p);
    int eliminar(int idPago);
    Pago obtenerPorId(int idPago); //trae un pago según su id
    List<Pago> listar(); //trae todos los pagos
    List<Pago> listarPorAlumno(int idAlumno); //trae los pagos de un alumno especif.
}