package br.ifsp.infection.service;

import br.ifsp.infection.Exceptions.NoSuchElementException;
import br.ifsp.infection.model.Bulletin;
import br.ifsp.infection.persistence.BulletinDTO;
import br.ifsp.infection.persistence.BulletinDao;

import java.sql.SQLException;

public class RemoveBulletinService {
    private final BulletinDao<Bulletin, Integer> bulletinDao;

    public RemoveBulletinService(BulletinDao<Bulletin, Integer> bulletinDao) {
        this.bulletinDao = bulletinDao;
    }

    public void remove(int id) throws SQLException {
        if (bulletinDao.existsById(id)) throw new NoSuchElementException("O bulletin  deve existir no banco para remove-lo");

        bulletinDao.delete(id);
    }
}
