package br.ifsp.infection.service;

import br.ifsp.infection.model.Bulletin;
import br.ifsp.infection.persistence.BulletinDTO;

public class tranfDTO {
    public static BulletinDTO toDTO(Bulletin bulletin){
        return new BulletinDTO(bulletin.getId(), bulletin.getCity(), bulletin.getState(),
                bulletin.getInfected(), bulletin.getDeaths(), bulletin.getIcuRatio(), bulletin.getDate());
    }

    public static Bulletin fromDTO(BulletinDTO bulletinDTO){
        return new Bulletin(bulletinDTO.id(), bulletinDTO.city(), bulletinDTO.state(),
                bulletinDTO.infected(), bulletinDTO.deaths(), bulletinDTO.icuRatio(), bulletinDTO.date());
    }
}
