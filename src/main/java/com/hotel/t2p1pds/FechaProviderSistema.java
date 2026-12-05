package com.hotel.t2p1pds;

import java.time.LocalDate;

public class FechaProviderSistema implements FechaProvider {
    @Override
    public LocalDate hoy() {
        return LocalDate.now();
    }
}