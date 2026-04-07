package com.example.parcialformab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.parcialformab.service.PedidoService;

import lombok.RequiredArgsConstructor;

import com.example.parcialformab.dto.PedidoResponse;
import com.example.parcialformab.dto.pedidoRequest;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {
private final PedidoService pedidoService;

@PostMapping("listarcrear")
public ResponseEntity <PedidoResponse> crearPedido(@RequestBody  pedidoRequest request){
    PedidoResponse pCreado=pedidoService.crearPedido(request);
    return new ResponseEntity<>(pCreado, HttpStatus.CREATED);
}

/*@GetMapping("/listar")
public ResponseEntity<Page<PedidoResponse>> listarPedido(Pageable pageable){
    return ResponseEntity.ok(pedidoService.listarPedidos(pageable));

}

*/

}
