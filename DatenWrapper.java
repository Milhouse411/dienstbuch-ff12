package de.ff12.dienstbuch.model;

import lombok.Data;
import java.util.List;

@Data
public class DatenWrapper {
    private List<Person> personen;
    private List<Dienst> dienste;
}
