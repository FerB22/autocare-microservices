package com.autocare.booking_service.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * DTO de entrada para la creación de una cita.
 * Separa los datos que el cliente envía (API) de la entidad JPA (BD).
 * Las validaciones de Jakarta Validation viven aquí, no en la entidad.
 */
public class CitaRequestDTO {

    @NotBlank(message = "El id del vehículo es obligatorio")
    private String idVehiculo;

    @NotBlank(message = "El id del cliente es obligatorio")
    private String idCliente;

    @NotNull(message = "La fecha y hora son obligatorias")
    @Future(message = "La cita debe ser en una fecha futura")
    private LocalDateTime fechaHora;

    @NotBlank(message = "El motivo es obligatorio")
    private String motivoBreve;

    // Getters y Setters
    public String getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(String idVehiculo) { this.idVehiculo = idVehiculo; }

    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public String getMotivoBreve() { return motivoBreve; }
    public void setMotivoBreve(String motivoBreve) { this.motivoBreve = motivoBreve; }
}