package pe.cibertec.hotel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RegistroHabitacionServiceTest {

    private static final ZoneId ZONA = ZoneId.of("America/Lima");
    private static final LocalDate HOY = LocalDate.of(2026, 12, 4);
    private static final LocalDate FECHA_FUTURA = HOY.plusDays(5);

    @Mock
    private HabitacionRepository repository;

    private RegistroHabitacionService service;

    @BeforeEach
    void setUp() {
        Clock relojFijo = Clock.fixed(HOY.atStartOfDay(ZONA).toInstant(), ZONA);
        service = new RegistroHabitacionService(repository, relojFijo);
    }

    @Test
    @DisplayName("TC01: campo en blanco muestra 'Debe ingresar los datos requeridos'")
    void campoEnBlancoMuestraDatosRequeridos() {
        String resultado = service.registrar("", "Juan", FECHA_FUTURA);

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verify(repository, never()).guardar(any());
    }


    @Test
    @DisplayName("TC02: habitación 450 muestra 'Ingrese una habitación valida'")
    void habitacionFueraDeRangoMuestraHabitacionInvalida() {
        String resultado = service.registrar("450", "Juan", FECHA_FUTURA);

        assertEquals("Ingrese una habitación valida", resultado);
        verify(repository, never()).guardar(any());
    }



    @Test
    @DisplayName("TC03: cliente 'Ana' muestra mensaje de mínimo cuatro caracteres")
    void nombreConMenosDeCuatroLetrasMuestraNombreInvalido() {
        String resultado = service.registrar("205", "Ana", FECHA_FUTURA);

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verify(repository, never()).guardar(any());
    }



    @Test
    @DisplayName("TC04: fecha igual a hoy muestra 'Debe ingresar una fecha valida'")
    void fechaIgualAHoyMuestraFechaInvalida() {
        String resultado = service.registrar("205", "Juan", HOY);

        assertEquals("Debe ingresar una fecha valida", resultado);
        verify(repository, never()).guardar(any());
    }


    @Test
    @DisplayName("TC05: datos válidos muestran 'El registro ha sido exitoso' y se guarda la reserva")
    void datosValidosRegistranLaReserva() {
        String resultado = service.registrar("205", "Juan Pérez", FECHA_FUTURA);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(repository).guardar(new Reserva("205", "Juan Pérez", FECHA_FUTURA));
    }

}