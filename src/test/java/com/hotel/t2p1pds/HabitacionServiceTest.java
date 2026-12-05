package com.hotel.t2p1pds;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HabitacionServiceTest {

    @Mock
    FechaProvider fechaProvider;

    @Test
    void test1_campoEnBlanco_muestraMensajeDeDatosRequeridos() {
        HabitacionService service = new HabitacionService(fechaProvider);

        String resultado = service.registrar("", "Carlos", LocalDate.of(2030, 1, 1));

        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    void test2_habitacionInvalida_muestraMensajeDeHabitacion() {
        HabitacionService service = new HabitacionService(fechaProvider);

        String resultado = service.registrar("405", "Carlos", LocalDate.of(2030, 1, 1));

        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    void test3_nombreCorto_muestraMensajeDeNombre() {
        HabitacionService service = new HabitacionService(fechaProvider);

        String resultado = service.registrar("105", "Ana", LocalDate.of(2030, 1, 1));

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }

    @Test
    void test4_fechaNoPosterior_muestraMensajeDeFecha() {
        LocalDate hoy = LocalDate.of(2026, 12, 5);
        when(fechaProvider.hoy()).thenReturn(hoy);
        HabitacionService service = new HabitacionService(fechaProvider);

        String resultado = service.registrar("105", "Carlos", hoy);

        assertEquals("Debe ingresar una fecha valida", resultado);
        verify(fechaProvider).hoy();
    }

    @Test
    void test5_datosValidos_registroExitoso() {
        when(fechaProvider.hoy()).thenReturn(LocalDate.of(2026, 12, 5));
        HabitacionService service = new HabitacionService(fechaProvider);

        String resultado = service.registrar("105", "Carlos", LocalDate.of(2026, 12, 6));

        assertEquals("El registro ha sido exitoso", resultado);
    }
}