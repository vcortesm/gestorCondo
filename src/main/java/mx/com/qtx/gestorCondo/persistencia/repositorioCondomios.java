package mx.com.qtx.gestorCondo.persistencia;

//ser una fachada para la base de datos


import mx.com.qtx.gestorCondo.DTO.condominioDTO;

//mapa inmutable de condominios para despues hacer un put all
//Crear un mapa inmutable con varias opciones para cargar un condominio
//Hacer una clase proveedor de datos que tenga todos los list.of de todas las clases
//
import java.util.List;


public class repositorioCondomios
{
 //   private static Map<condominioDTO> lstMininos = List.of(

    public condominioDTO leerCondominioXId (Long idCondo)
    {
        return null;
    }

    public int InsertarCondominio (condominioDTO condoAInsertar)
    {
        return 0;
    }

    public int ActualizaCondominio (condominioDTO condoAMod)
    {
        return 0;
    }

    public condominioDTO EliminarCondominio (condominioDTO condoAEliminar)
    {
        return null;
    }

    public List<condominioDTO> ListarCondominios(condominioDTO unCondo)
    {
        return null;
    }

    public List<condominioDTO> LeerCondominios()
    {
        return null;

    }

}
