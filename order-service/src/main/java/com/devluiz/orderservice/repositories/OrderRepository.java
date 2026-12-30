package com.devluiz.orderservice.repositories;

import com.devluiz.orderservice.entities.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    //O Spring Data lê o nome do metodo e monta a consulta
    Page<Order> findByClientId(Long id, Pageable pageable);

    //Busca o pedido ja filtrando pelo dono (WHERE ID = ? AND client_id = ?)
    Optional<Order> findByIdAndClientId(Long id, Long clientId);
}
