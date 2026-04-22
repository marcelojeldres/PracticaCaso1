package com.example.gestion_productos.service;

import com.example.gestion_productos.model.Producto;
import com.example.gestion_productos.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductoService {
    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> obtenerTodos(){
            return productoRepository.findAll();
    }

    public Producto guardar (Producto producto){
        return productoRepository.save(producto);
    }

    @Transactional
    public void eliminarPorNombre(String nombre){
        productoRepository.deleteByNombre(nombre);
    }



}
