package com.fag.lucasmartins.arquitetura_software.model.repository;

import com.fag.lucasmartins.arquitetura_software.model.bo.EventoBO;

public interface EventoRepository {

    EventoBO salvar(EventoBO bo);

    EventoBO buscarPorId(Long id);

}