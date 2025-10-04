package de.ff12.dienstbuch.model;

import lombok.Data;

@Data
public class Person {
    private String id;
    private String name;
    private Rolle rolle;
}
