package pe.cibertec.hotel;

import java.time.Clock;
import java.time.LocalDate;

public class RegistroHabitacionService {

    private final HabitacionRepository repository;
    private final Clock clock;

    public RegistroHabitacionService(HabitacionRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!numeroHabitacion.trim().matches("[1-3][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }
        return null;
    }
}