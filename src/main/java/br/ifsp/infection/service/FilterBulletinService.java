package br.ifsp.infection.service;

import br.ifsp.infection.model.Bulletin;
import br.ifsp.infection.model.State;
import br.ifsp.infection.persistence.BulletinDao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class FilterBulletinService {
    private final BulletinDao<Bulletin, Integer> bulletinDao;

    public FilterBulletinService(BulletinDao<Bulletin, Integer> bulletinDao) {
        this.bulletinDao = bulletinDao;
    }

    public List<Bulletin> filter(List<Bulletin> bulletins, String city, State state, LocalDate dataIni, LocalDate dataFim){
        return bulletins.stream().filter(b -> (city == null || Objects.equals(b.getCity(), city)) &&
                                                    (state == null || Objects.equals(b.getState(), state)) &&
                                                    (dataIni == null || b.getDate().isAfter(dataIni)) &&
                                                    (dataFim == null || b.getDate().isBefore(dataFim))).toList();
    }
}
