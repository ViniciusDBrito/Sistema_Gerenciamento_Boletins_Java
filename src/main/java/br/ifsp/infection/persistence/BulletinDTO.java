package br.ifsp.infection.persistence;

import br.ifsp.infection.model.State;

import java.time.LocalDate;

public record BulletinDTO(
        int id,
        String city,
        State state,
        int infected,
        int deaths,
        double icuRatio,
        LocalDate date
) {}

