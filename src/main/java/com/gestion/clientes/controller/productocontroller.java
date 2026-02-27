package com.gestion.clientes.controller;

import com.gestion.clientes.model.Productos;
import com.gestion.clientes.repository.ProductosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/productos") //
@CrossOrigin(origins = "*")
public class productocontroller {

    @Autowired
    private ProductosRepository productosRepository;

    @GetMapping
    public List<Productos> listarProductos() {
        return productosRepository.findAll();
    }

    @PostMapping
    public Productos guardarProducto(@RequestBody Productos producto) {
        Productos save = productosRepository.save(producto);

        return save;
    }
}
