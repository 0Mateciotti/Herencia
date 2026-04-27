package Entidades.Interfaces;

import Entidades.Enums.CalificacionCliente;

public interface Calificable {
    CalificacionCliente CalcularCalificacion(float ingresos,int inidiceCalificacion);
}
