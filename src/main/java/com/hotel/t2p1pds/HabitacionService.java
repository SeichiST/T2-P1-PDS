package com.hotel.t2p1pds;

import java.time.LocalDate;

public class HabitacionService {

    private final FechaProvider fechaProvider;

    static final String MSG_DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";

    public HabitacionService(FechaProvider fechaProvider) {
        this.fechaProvider = fechaProvider;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        if (habitacion == null || habitacion.isBlank()
                || cliente == null || cliente.isBlank()
                || fechaReserva == null) {
            return MSG_DATOS_REQUERIDOS;
        }
        return null;
    }
}