package com.guardianacademy.inventory.repository;

import com.guardianacademy.inventory.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    // El Patrón Repository aísla la capa de datos. 
    // Podemos agregar búsquedas personalizadas si las necesitamos en el futuro.
}