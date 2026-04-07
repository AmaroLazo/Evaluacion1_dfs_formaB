package com.example.parcialformab.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.example.parcialformab.dto.PedidoResponse;
import com.example.parcialformab.dto.pedidoRequest;
import com.example.parcialformab.model.Pedido;
import com.example.parcialformab.repository.PedidoRepository;


public interface PedidoService {

    PedidoResponse crearPedido(pedidoRequest request);
    
 
    PedidoResponse buscarId(long id);
    void eliminarPedido(long id);
    PedidoResponse actualizarPedido(Long id, pedidoRequest request);
    



}
