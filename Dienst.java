package de.ff12.dienstbuch.model;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class Dienst {
    private String id;
    private String titel;
    private LocalDate datum;
    private String ort;
    private List<Anwesenheit> anwesenheiten;
}
