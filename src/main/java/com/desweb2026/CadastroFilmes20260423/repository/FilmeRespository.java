package com.desweb2026.CadastroFilmes20260423.repository;

import com.desweb2026.CadastroFilmes20260423.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmeRespository extends JpaRepository<Filme,Long> {
}
