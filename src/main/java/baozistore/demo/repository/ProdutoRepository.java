package baozistore.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import baozistore.demo.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}