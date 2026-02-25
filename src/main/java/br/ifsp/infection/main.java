package br.ifsp.infection;

import br.ifsp.infection.model.Bulletin;
import br.ifsp.infection.persistence.BulletinDTO;
import br.ifsp.infection.persistence.SqliteBulletinDao;
import br.ifsp.infection.service.tranfDTO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static br.ifsp.infection.model.State.MG;
import static br.ifsp.infection.model.State.SP;

public class main {
    public static void main(String[] args) throws SQLException {
        Bulletin b1 = new Bulletin(3312311, "São Carlos", SP, 100, 30, 4.5, LocalDate.now().minusDays(10));
        Bulletin b2 = new Bulletin(41421312, "Riberão Preto", SP, 200, 20, 6.5, LocalDate.now().minusDays(5));
        Bulletin b3 = new Bulletin(511243133, "Belo Horizonte", MG, 45, 5, 9.5, LocalDate.now().minusDays(15));

        BulletinDTO bDTO1 = tranfDTO.toDTO(b1);
        BulletinDTO bDTO2 = tranfDTO.toDTO(b2);
        BulletinDTO bDTO3 = tranfDTO.toDTO(b3);

        SqliteBulletinDao dao = new SqliteBulletinDao();
        dao.insert(bDTO1);
        dao.insert(bDTO2);
        dao.insert(bDTO3);

        List<BulletinDTO> lista = dao.findAll();

        for (BulletinDTO b : lista) {
            System.out.println(b);
        }

        System.out.println(dao.existsById(bDTO1.id()));
        dao.delete(bDTO1.id());
        System.out.println(STR."Após remover o id: \{bDTO1.id()}");
        lista = dao.findAll();
        for (BulletinDTO b : lista) {
            System.out.println(b);
        }
        System.out.println(dao.existsById(bDTO1.id()));

        bDTO2 = new BulletinDTO(
                bDTO2.id(),
                "Ibatéxas",
                bDTO2.state(),
                999,
                bDTO2.deaths(),
                bDTO2.icuRatio(),
                bDTO2.date()
        );
        dao.update(bDTO2);
        System.out.println(STR."Alteração no id: \{bDTO2.id()}");
        System.out.println(bDTO2);

    }
}
