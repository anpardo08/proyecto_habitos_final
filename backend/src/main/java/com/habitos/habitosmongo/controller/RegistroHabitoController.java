package com.habitos.habitosmongo.controller;

import com.habitos.habitosmongo.model.RegistroHabito;
import com.habitos.habitosmongo.response.ApiResponse;
import com.habitos.habitosmongo.service.RegistroHabitoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/registros")
public class RegistroHabitoController {

    @Autowired
    private RegistroHabitoService service;

    @GetMapping
    public ApiResponse<List<RegistroHabito>> listar() {
        return new ApiResponse<>(200, "Lista de registros", service.listar());
    }

    @PostMapping("/habito/{habitoId}")
    public ApiResponse<RegistroHabito> guardar(
            @PathVariable String habitoId,
            @RequestBody RegistroHabito registro) {
        return new ApiResponse<>(201, "Registro guardado", service.guardar(habitoId, registro));
    }

    @GetMapping("/semana")
    public ApiResponse<List<RegistroHabito>> listarPorSemana() {
        return new ApiResponse<>(200, "Registros de la semana", service.listarPorSemana());
    }

    @GetMapping("/mes")
    public ApiResponse<List<RegistroHabito>> listarPorMes() {
        return new ApiResponse<>(200, "Registros del mes", service.listarPorMes());
    }

    @GetMapping("/habito/{habitoId}")
    public ApiResponse<List<RegistroHabito>> listarPorHabito(
            @PathVariable String habitoId) {
        return new ApiResponse<>(200, "Registros del hábito", service.listarPorHabito(habitoId));
    }
}