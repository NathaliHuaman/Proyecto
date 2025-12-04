package Interfaz;

import Entidades.Usuarios;
import java.util.List;

public interface Usuariointerfas {
    
    public int createUsuarios(Usuarios usuario);
    
    public List<Usuarios> listUsuario();
    

    public int actualizarUsuarios(Usuarios usuario);
    
    public int eliminarUsuarios(int id);
    
    public Usuarios obtnerporid(int id);
}
