package Interfaz;

import Entidades.Usuarios;

public interface LoginInterface {

    // Valida credenciales en la BD y devuelve el usuario si es válido o sino null
    Usuarios validar(String nombre, String clave);

    //Obtiene un usuario por nombre de usuario (para otras verificaciones).
    Usuarios obtenerPorNombre(String nombre);
}