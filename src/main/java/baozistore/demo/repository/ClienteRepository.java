package baozistore.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import baozistore.demo.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}