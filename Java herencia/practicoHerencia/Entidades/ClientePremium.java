package Entidades;

import Entidades.Enums.CalificacionCliente;

import java.time.LocalDate;
import java.util.Date;

public class ClientePremium extends Cliente{
    private int limiteDeCreditoPremium;
    private String ejecutivoDeCuenta;

    //Agregado por mi
    private boolean congelado;
    private int contadorMesesSinCumplir;
    private int ingresos;
    private static final int INDICECALIFICACON = 3;
    
    public ClientePremium(int id, int cuit, String nombre, String apellido, String direccion, String email, LocalDate fechaAlta, int limiteDeCupoPremium, String ejecutivoDeCuenta) {
        super(id, cuit, nombre, apellido, direccion, email, fechaAlta);
        this.limiteDeCreditoPremium  = limiteDeCupoPremium;
        this.ejecutivoDeCuenta = ejecutivoDeCuenta;
        this.contadorMesesSinCumplir = 0;//siempre inicia en 0
        this.setCalificacion(CalificacionCliente.PREMIUM);//inicia en premium porque el usuario "gano" ser premium asi que doy por hecho que ya cumplio con la condicion
        super.setTipo("CLIENTE PREMIUM");
    }


    public String getEjecutivoDeCuenta() {
        return ejecutivoDeCuenta;
    }

    public void setEjecutivoDeCuenta(String ejecutivoDeCuenta) {
        ejecutivoDeCuenta = ejecutivoDeCuenta;
    }

    public int getLimiteDeCreditoPremium() {
        return limiteDeCreditoPremium;
    }

    public void setLimiteDeCreditoPremium(int limiteDeCreditoPremium) {
        this.limiteDeCreditoPremium = limiteDeCreditoPremium;
    }

    @Override
    public CalificacionCliente CalcularCalificacion(float ingresos,int inidiceCalificacion) {
        if(!verificarCumplimientoMensual(ingresos,inidiceCalificacion)){
            this.setCalificacion(CalificacionCliente.CONGELADO);
        }
        return CalificacionCliente.AVANZADO;
    }
    public boolean verificarCumplimientoMensual(float ingresos,int inidiceCalificacion){
        boolean retorno = true;
        if(ingresos < 500000 * inidiceCalificacion){
            contadorMesesSinCumplir ++;
            retorno = false;
        }
        return retorno;
    }


}
