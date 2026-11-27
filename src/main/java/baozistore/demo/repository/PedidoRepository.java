package baozistore.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import baozistore.demo.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}