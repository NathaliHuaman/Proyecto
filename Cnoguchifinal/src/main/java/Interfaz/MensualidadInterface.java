package Interfaz;

import java.util.List;


import Entidades.Mensualidad;

public interface MensualidadInterface {
	
	public void generarMensualidades(int idMatricula, String tipoDescuento);
    public List<Mensualidad> listarMensualidadesPorDni(String dni);
    public int pagarMensualidad(int idMensualidad);

    // --- NUEVOS MÉTODOS (Para corrección de errores) ---
    
    // Permite corregir el monto de una cuota específica
    public int editarMontoMensualidad(int idMensualidad, double nuevoMonto);
    
    // Permite borrar una cuota (CUIDADO CON ESTO)
    public int eliminarMensualidad(int idMensualidad);

	
	
	

}
