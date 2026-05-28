package com.habitos.habitosmongo.service;

import com.habitos.habitosmongo.model.Habito;
import com.habitos.habitosmongo.repository.HabitoRepository;
import com.habitos.habitosmongo.repository.RegistroHabitoRepository;
import com.habitos.habitosmongo.exception.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitoService {

    @Autowired
    private HabitoRepository habitoRepository;

    @Autowired
    private RegistroHabitoRepository registroHabitoRepository;

    public List<Habito> listar() {
        return habitoRepository.findAll();
    }

    public Habito guardar(Habito habito) {
        return habitoRepository.save(habito);
    }

    public Habito actualizar(String id, Habito habito) {
        Habito existente = habitoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hábito no encontrado"));

        existente.setNombre(habito.getNombre());
        existente.setDescripcion(habito.getDescripcion());
        existente.setDiasSemana(habito.getDiasSemana());
        existente.setHoraProgramada(habito.getHoraProgramada());
        existente.setFrecuenciaSemanal(habito.getFrecuenciaSemanal());

        return habitoRepository.save(existente);
    }

    public Habito completar(String id) {
        Habito existente = habitoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hábito no encontrado"));

        if (existente.getCompletado() == null) {
            existente.setCompletado(true);
        } else {
            existente.setCompletado(!existente.getCompletado());
        }

        return habitoRepository.save(existente);
    }

    public void eliminar(String id) {
        Habito existente = habitoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hábito no encontrado"));

        registroHabitoRepository.deleteByHabitoId(id);
        habitoRepository.delete(existente);
    }
}
