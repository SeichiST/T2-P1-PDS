package com.hotel.t2p1pds;

import java.time.LocalDate;

public class HabitacionService {

    private final FechaProvider fechaProvider;

    public HabitacionService(FechaProvider fechaProvider) {
        this.fechaProvider = fechaProvider;
    }

    public String registrar(String habitacion, String cliente, LocalDate fechaReserva) {
        return null;
    }
}