package mx.com.qtx.gestorCondo.DTO;

import mx.com.qtx.gestorCondo.negocio.Persona;

public class deptoDTO
{

    private int idDepto;
    private boolean ocupado;
    private double rentaMensual;
    private String numDepto;
    private String idInquilino;
    private String IdCondominio;

    public String getIdCondominio() {
        return IdCondominio;
    }

    public void setIdCondominio(String idCondominio) {
        IdCondominio = idCondominio;
    }

    public int getIdDepto() {
        return idDepto;
    }

    public void setIdDepto(int idDepto) {
        this.idDepto = idDepto;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public double getRentaMensual() {
        return rentaMensual;
    }

    public void setRentaMensual(double rentaMensual) {
        this.rentaMensual = rentaMensual;
    }

    public String getNumDepto() {
        return numDepto;
    }

    public void setNumDepto(String numDepto) {
        this.numDepto = numDepto;
    }

    public String getIdInquilino() {
        return idInquilino;
    }

    public void setIdInquilino(String idInquilino) {
        this.idInquilino = idInquilino;
    }

    public deptoDTO(int idDepto, boolean ocupado, double rentaMensual, String numDepto, String idInquilino, String idCondominio) {
        this.idDepto = idDepto;
        this.ocupado = ocupado;
        this.rentaMensual = rentaMensual;
        this.numDepto = numDepto;
        this.idInquilino = idInquilino;
        IdCondominio = idCondominio;
    }

    public deptoDTO()
    {

    }
}
