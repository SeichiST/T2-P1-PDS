package com.hotel.t2p1pds;

import java.time.LocalDate;

public class HabitacionService {

    private final FechaProvider fechaProvider;

    private boolean hayCamposVacios(String habitacion, String cliente, LocalDate fecha) {
        return habitacion == null || habitacion.isBlank()
                || cliente == null || cliente.isBlank()
                || fecha == null;
    }

    private boolean esHabitacionValida(String habitacion) {
        return habitacion.matches("^[1-3][0-9]{2}$");
    }

    static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    static final String MSG_HABITACION = "Ingrese una habitación valida";

    public HabitacionService(FechaProvider fechaProvider) {
        this.fechaProvider = fechaProvider;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (hayCamposVacios(habitacion, cliente, fechaReserva)) {
            return MSG_DATOS_REQUERIDOS;
        }
        if (!esHabitacionValida(habitacion)) {
            return MSG_HABITACION;
        }
        return null;
    }

}