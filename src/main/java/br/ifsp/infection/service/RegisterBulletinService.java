package br.ifsp.infection.service;

import br.ifsp.infection.persistence.BulletinDTO;
import br.ifsp.infection.persistence.BulletinDao;
import br.ifsp.infection.Exceptions.EntityAlreadyExistsException;
import br.ifsp.infection.model.Bulletin;

import java.sql.SQLException;

public class RegisterBulletinService {
    private final BulletinDao<BulletinDTO, Integer> bulletinDao;

    public RegisterBulletinService(BulletinDao<BulletinDTO, Integer> bulletinDao) {
        this.bulletinDao = bulletinDao;
    }

    public void register(Bulletin bulletin) throws SQLException {
        if (bulletin == null) throw new RuntimeException("O bulletin não pode ser nulo");
        if(bulletinDao.existsById(bulletin.getId())) throw new EntityAlreadyExistsException("O boletim já esta inserido no banco");

        BulletinDTO bulletinDTO = tranfDTO.toDTO(bulletin);

        bulletinDao.insert(bulletinDTO);
    }


}
