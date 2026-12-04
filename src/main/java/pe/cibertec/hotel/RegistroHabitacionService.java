package pe.cibertec.hotel;

import java.time.Clock;
import java.time.LocalDate;

public class RegistroHabitacionService {

    private static final String FORMATO_HABITACION = "[1-3][0-9]{2}";
    private static final String SOLO_LETRAS_Y_ESPACIOS = "[\\p{L} ]+";
    private static final int MINIMO_LETRAS = 4;

    private final HabitacionRepository repository;
    private final Clock clock;

    public RegistroHabitacionService(HabitacionRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (estaVacio(numeroHabitacion) || estaVacio(nombreCliente) || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!esHabitacionValida(numeroHabitacion)) {
            return "Ingrese una habitación valida";
        }
        if (!esNombreValido(nombreCliente)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!esFechaFutura(fechaReserva)) {
            return "Debe ingresar una fecha valida";
        }
        repository.guardar(new Reserva(numeroHabitacion.trim(), nombreCliente.trim(), fechaReserva));
        return "El registro ha sido exitoso";
    }

    private boolean estaVacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private boolean esHabitacionValida(String numero) {
        return numero.trim().matches(FORMATO_HABITACION);
    }

    private boolean esNombreValido(String nombre) {
        String limpio = nombre.trim();
        long letras = limpio.chars().filter(Character::isLetter).count();
        return limpio.matches(SOLO_LETRAS_Y_ESPACIOS) && letras >= MINIMO_LETRAS;
    }

    private boolean esFechaFutura(LocalDate fecha) {
        return fecha.isAfter(LocalDate.now(clock));
    }
}