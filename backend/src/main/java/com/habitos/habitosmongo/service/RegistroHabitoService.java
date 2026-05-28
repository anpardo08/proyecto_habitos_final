package com.habitos.habitosmongo.service;

import com.habitos.habitosmongo.model.Habito;
import com.habitos.habitosmongo.model.RegistroHabito;
import com.habitos.habitosmongo.repository.HabitoRepository;
import com.habitos.habitosmongo.repository.RegistroHabitoRepository;
import com.habitos.habitosmongo.exception.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RegistroHabitoService {

    @Autowired
    private RegistroHabitoRepository registroRepo;

    @Autowired
    private HabitoRepository habitoRepo;

    public List<RegistroHabito> listar() {
        return registroRepo.findAll();
    }

    public RegistroHabito guardar(String habitoId, RegistroHabito registro) {
        Habito habito = habitoRepo.findById(habitoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Hábito no encontrado"));
        registro.setHabito(habito);
        return registroRepo.save(registro);
    }

    public List<RegistroHabito> listarPorSemana() {
        LocalDate hoy = LocalDate.now();
        LocalDate inicioSemana = hoy.minusDays(hoy.getDayOfWeek().getValue() - 1);
        LocalDate finSemana = inicioSemana.plusDays(6);
        return registroRepo.findByFechaBetween(inicioSemana, finSemana);
    }

    public List<RegistroHabito> listarPorMes() {
        LocalDate hoy = LocalDate.now();
        LocalDate inicioMes = hoy.withDayOfMonth(1);
        LocalDate finMes = hoy.withDayOfMonth(hoy.lengthOfMonth());
        return registroRepo.findByFechaBetween(inicioMes, finMes);
    }

    public List<RegistroHabito> listarPorHabito(String habitoId) {
        return registroRepo.findByHabitoId(habitoId);
    }
}
