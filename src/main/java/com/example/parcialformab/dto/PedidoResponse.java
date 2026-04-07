package com.example.parcialformab.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoResponse {
    private Long id;
    private String nombreCliente;
   
    private String rutCliente;

  
    private boolean activo;

    

    private String fechaPedido;

    

    private Double montoTotal;


    private String producto;
}
