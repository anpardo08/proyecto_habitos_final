package com.habitos.habitosmongo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;

@Document(collection = "registros")
public class RegistroHabito {

    @Id
    private String id;

    private LocalDate fecha;
    private Boolean realizado = false;
    private Habito habito;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Boolean getRealizado() { return realizado; }
    public void setRealizado(Boolean realizado) { this.realizado = realizado; }

    public Habito getHabito() { return habito; }
    public void setHabito(Habito habito) { this.habito = habito; }
}
