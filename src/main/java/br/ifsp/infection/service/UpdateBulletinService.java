package br.ifsp.infection.service;

import br.ifsp.infection.Exceptions.NoSuchElementException;
import br.ifsp.infection.persistence.BulletinDTO;
import br.ifsp.infection.persistence.BulletinDao;
import br.ifsp.infection.model.Bulletin;

import java.sql.SQLException;

public class UpdateBulletinService {
    private final BulletinDao<BulletinDTO, Integer> bulletinDao;

    public UpdateBulletinService(BulletinDao<BulletinDTO, Integer> bulletinDao) {
        this.bulletinDao = bulletinDao;
    }

    public void update(Bulletin bulletin) throws SQLException {
        if(bulletin == null) throw new RuntimeException("O bulletin não pode ser nulo");
        if (!(bulletinDao.existsById(bulletin.getId()))) throw new NoSuchElementException("O bulletin  deve existir no banco para atualiza-lo");

        BulletinDTO bulletinDTO = tranfDTO.toDTO(bulletin);

        bulletinDao.update(bulletinDTO);
    }
}
