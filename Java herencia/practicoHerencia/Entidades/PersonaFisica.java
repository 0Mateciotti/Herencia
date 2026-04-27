package Entidades;

import Entidades.Enums.CalificacionCliente;

import java.time.LocalDate;
import java.util.Date;

public class PersonaFisica extends Cliente {
    private int dni;
    private float ingresos;
    private LocalDate fechaNacimiento;
    private String profesion;
    private final int INDICECALIFICACION = 1;

    public PersonaFisica(int id, int cuit, String nombre, String apellido, String direccion, String email, LocalDate fechaAlta, int dni,float ingresos,LocalDate fechaNacimiento,String profesion){
        super(id, cuit, nombre, apellido, direccion,email,fechaAlta);
        this.dni =dni;
        this.ingresos=ingresos;
        this.fechaNacimiento=fechaNacimiento;
        this.profesion=profesion;
        setCalificacion(CalcularCalificacion(ingresos, INDICECALIFICACION));
        super.setTipo("PERSONA FISICA");

    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public float getIngresos() {
        return ingresos;
    }

    public void setIngresos(float ingresos) {
        this.ingresos = ingresos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }



}

