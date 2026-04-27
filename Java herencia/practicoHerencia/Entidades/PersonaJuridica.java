package Entidades;

import Entidades.Enums.CalificacionCliente;

import java.time.LocalDate;
import java.util.Date;

public class PersonaJuridica extends Cliente{
    private String razonSocial;
    private String rubro;
    private String representanteLegal;
    private float ingresos;
    private final int INDICECALIFICACON = 3;


    public PersonaJuridica(int id, int cuit, String nombre, String apellido, String direccion, String email, LocalDate fechaAlta, String razonSocial, String rubro, String representanteLegal, float ingresos){
        super(id, cuit, nombre, apellido, direccion,email,fechaAlta);
        this.razonSocial=razonSocial;
        this.rubro=rubro;
        this.representanteLegal=representanteLegal;
        this.ingresos=ingresos;
        this.setCalificacion(CalcularCalificacion(ingresos,INDICECALIFICACON));
        super.setTipo("PERSONA JURIDICA");
    }
    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        rubro = rubro;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

}
