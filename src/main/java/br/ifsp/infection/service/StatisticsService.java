package br.ifsp.infection.service;

import br.ifsp.infection.model.Bulletin;

import java.util.List;

public class StatisticsService {
    public StatisticsData createStatistics(List<Bulletin> bulletins){
        int totalCases = bulletins.stream().mapToInt(Bulletin::getInfected).reduce(0, Integer::sum);

        int totalDeaths = bulletins.stream().mapToInt(Bulletin::getDeaths).reduce(0, Integer::sum);

        double averageIcu = bulletins.stream().mapToDouble(Bulletin::getIcuRatio).average().orElse(0.0);

        return new StatisticsData(totalCases, totalDeaths, averageIcu);
    }
}
