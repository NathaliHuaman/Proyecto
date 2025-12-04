package Interfaz;

import java.util.List;
import Entidades.Comprobante;

public interface ComprobanteInterfaz {

    public int createComprobante(Comprobante c);

    public List<Comprobante> listComprobante();

    public int actualizarComprobante(Comprobante c);

    public int eliminarComprobante(int id);

    public Comprobante obtnerporid(int id);
}