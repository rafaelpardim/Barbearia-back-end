package com.barbearia.api.repository;
import com.barbearia.api.entity.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BarbeiroRepository extends JpaRepository<Barbeiro, Long> {}
