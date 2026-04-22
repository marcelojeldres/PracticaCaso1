package com.example.gestion_productos.repository;


import com.example.gestion_productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    void deleteByNombre(String nombre);

}
