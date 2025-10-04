package de.ff12.dienstbuch.model;

import lombok.Data;

@Data
public class Anwesenheit {
    private String personId;
    private boolean anwesend;
    private boolean gast;
}
