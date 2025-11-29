package mx.com.qtx.gestorCondo.DTO;

import mx.com.qtx.gestorCondo.negocio.Condominio;
import mx.com.qtx.gestorCondo.negocio.Departamento;

public class personaDTO
{
    private String id;
    private String nombre;
    private String telefono;
    private String Iddepto;
    private String IdCondoAdministrado;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getIddepto() {
        return Iddepto;
    }

    public void setIddepto(String iddepto) {
        Iddepto = iddepto;
    }

    public String getIdCondoAdministrado() {
        return IdCondoAdministrado;
    }

    public void setIdCondoAdministrado(String idCondoAdministrado) {
        IdCondoAdministrado = idCondoAdministrado;
    }

    public personaDTO(String id, String nombre, String telefono, String iddepto, String idCondoAdministrado) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        Iddepto = iddepto;
        IdCondoAdministrado = idCondoAdministrado;
    }

    public personaDTO() {
    }
}
