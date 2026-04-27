package Entidades;

import Entidades.Enums.CalificacionCliente;
import Entidades.Interfaces.Calificable;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

public class Cliente implements Calificable {

    private int id;
    private int cuit;
    private String nombre;
    private String apellido;
    private String direccion;
    private String email;
    private LocalDate fechaAlta;
    private CalificacionCliente calificacion = CalificacionCliente.NINGUNA;
    private String tipo;//CREADO POR MI

    private Cliente(){}

    Cliente(int id, int cuit, String nombre, String apellido, String direccion, String email, LocalDate fechaAlta) {
       this.id = id;
       this.cuit = cuit;
       this.nombre = nombre;
       this.apellido = apellido;
       this.direccion = direccion;
       this.email = email;
       this.fechaAlta = fechaAlta;
       this.tipo = tipo;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getcuit() {
        return cuit;
    }

    public void setcuit(int cuit) {
        this.cuit = cuit;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public CalificacionCliente getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(CalificacionCliente calificacion) {
        this.calificacion = calificacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public CalificacionCliente CalcularCalificacion(float ingresos, int inidiceCalificacion) {
        if (ingresos > 0 && ingresos < 100000 * inidiceCalificacion) {
            return CalificacionCliente.BAJO;
        } else if (ingresos >= 100000 * inidiceCalificacion && ingresos < 500000 * inidiceCalificacion) {
            return CalificacionCliente.MEDIO;
        } else if (ingresos >= 500000 * inidiceCalificacion) {
            return CalificacionCliente.AVANZADO;
        }
        return CalificacionCliente.NINGUNA;
    }
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("=========="+ "CALIFICACION: "+this.getCalificacion()+"=========="+ "\n");
        sb.append("NOMBRE: "+this.getNombre()+"\n");
        sb.append("APELLIDO: "+this.getApellido()+"\n");
        sb.append("DIRECCION: "+this.getDireccion()+"\n");
        sb.append("EMAIL: "+this.getEmail()+"\n");
        sb.append("TIPO:"+this.getTipo()+"\n");
        return sb.toString();
    }
}
