package pe.cibertec.hotel;

import java.time.LocalDate;

public record Reserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
}