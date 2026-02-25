package br.ifsp.infection.service;

public record StatisticsData(
        int totalCases,
        int totalDeaths,
        double averageIcu
) {}
