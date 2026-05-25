package com.autocare.billing_service.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO de entrada para la generación de una factura.
 * Recibe solo los datos que el cliente debe proveer.
 * Los campos calculados (subtotal, impuesto, total) los genera el servicio.
 */
public class FacturaRequestDTO {

    @NotBlank(message = "El id de la orden es obligatorio")
    private String idOrden;

    @NotBlank(message = "El id del cliente es obligatorio")
    private String idCliente;

    // Getters y Setters
    public String getIdOrden() { return idOrden; }
    public void setIdOrden(String idOrden) { this.idOrden = idOrden; }

    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }
}