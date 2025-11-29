package mx.com.qtx.gestorCondo.DTO;

import mx.com.qtx.gestorCondo.negocio.Departamento;
import mx.com.qtx.gestorCondo.negocio.Persona;

import java.util.ArrayList;

public class condominioDTO
{
    private Integer idCondo;
    private String nombreCondo;
    private String direccion;
    private String idAdministrador;

    public Integer getIdCondo() {   return idCondo; }

    public void setIdCondo(Integer idCondo) { this.idCondo = idCondo;   }

    public String getNombreCondo() {        return nombreCondo;    }

    public void setNombreCondo(String nombreCondo) { this.nombreCondo = nombreCondo;    }

    public String getDireccion() {    return direccion;    }

    public void setDireccion(String direccion) {        this.direccion = direccion;    }

    public String getIdAdministrador() {        return idAdministrador;    }

    public void setIdAdministrador(String idAdministrador) { this.idAdministrador = idAdministrador; }

    public condominioDTO(Integer idCondo, String nombreCondo, String direccion, String idAdministrador)
    {
        this.idCondo = idCondo;
        this.nombreCondo = nombreCondo;
        this.direccion = direccion;
        this.idAdministrador = idAdministrador;
    }

    public condominioDTO()
    {

    }
}
