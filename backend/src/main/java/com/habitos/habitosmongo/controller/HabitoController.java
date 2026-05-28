package com.habitos.habitosmongo.controller;

import com.habitos.habitosmongo.model.Habito;
import com.habitos.habitosmongo.response.ApiResponse;
import com.habitos.habitosmongo.service.HabitoService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/habitos")
public class HabitoController {

    @Autowired
    private HabitoService service;

    @GetMapping
    public ApiResponse<List<Habito>> listar() {
        return new ApiResponse<>(200, "Lista de hábitos", service.listar());
    }

    @PostMapping
    public ApiResponse<Habito> guardar(@Valid @RequestBody Habito habito) {
        return new ApiResponse<>(201, "Hábito creado correctamente", service.guardar(habito));
    }

    @PutMapping("/{id}")
    public ApiResponse<Habito> actualizar(
            @PathVariable String id,
            @Valid @RequestBody Habito habito) {
        return new ApiResponse<>(200, "Hábito actualizado correctamente", service.actualizar(id, habito));
    }

    @PutMapping("/{id}/completar")
    public ApiResponse<Habito> completar(@PathVariable String id) {
        return new ApiResponse<>(200, "Estado actualizado", service.completar(id));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> eliminar(@PathVariable String id) {
        service.eliminar(id);
        return new ApiResponse<>(200, "Hábito eliminado correctamente", null);
    }
}
