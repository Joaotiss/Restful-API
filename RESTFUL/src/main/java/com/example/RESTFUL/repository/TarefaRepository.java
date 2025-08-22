package com.example.RESTFUL.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RESTFUL.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
