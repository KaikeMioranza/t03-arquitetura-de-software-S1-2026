package com.fag.lucasmartins.arquitetura_software.model.service;

import com.fag.lucasmartins.arquitetura_software.model.bo.EventoBO;

public interface EventoService {

    EventoBO criarEvento(EventoBO eventoBO);

    void comprarIngresso(Long id);
}