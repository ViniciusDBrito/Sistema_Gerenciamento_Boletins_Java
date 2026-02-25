package br.ifsp.infection.persistence;

import br.ifsp.infection.model.Bulletin;
import br.ifsp.infection.model.State;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SqliteBulletinDao implements BulletinDao<BulletinDTO, Integer> {

    @Override
    public void insert(BulletinDTO b) throws SQLException {
        String sql = "INSERT INTO bulletins (id, city, state, infected, deaths, icu_ratio, date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try(var statement = ConnectionFactory.getPreparedStatement(sql)){
            statement.setInt(1, b.id());
            statement.setString(2, b.city());
            statement.setString(3, b.state().toString());
            statement.setInt(4, b.infected());
            statement.setInt(5, b.deaths());
            statement.setDouble(6, b.icuRatio());
            statement.setString(7, b.date().toString());
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Integer id) throws SQLException{
        String sql = "DELETE FROM bulletins WHERE id = ?";
        try(var statement = ConnectionFactory.getPreparedStatement(sql)){
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(BulletinDTO b) throws SQLException{
        String sql = "UPDATE bulletins SET city = ?, state = ?, infected = ?, deaths = ?, icu_ratio = ?, date = ? WHERE id = ?";
        try(var statement = ConnectionFactory.getPreparedStatement(sql)){
            statement.setString(1, b.city());
            statement.setString(2, b.state().toString());
            statement.setInt(3, b.infected());
            statement.setInt(4, b.deaths());
            statement.setDouble(5, b.icuRatio());
            statement.setString(6, b.date().toString());
            statement.setInt(7, b.id());
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean existsById(Integer id) {
        String sql = "SELECT * FROM bulletins WHERE id = ?";
        try(var statement = ConnectionFactory.getPreparedStatement(sql)){
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<BulletinDTO> findAll() {
        List<BulletinDTO> bulletinDTOS = new ArrayList<>();
        String sql = "SELECT * FROM bulletins";
        try(var statement = ConnectionFactory.getPreparedStatement(sql)) {
            ResultSet rs = statement.executeQuery();
            while (rs.next()){
                int id = rs.getInt("id");
                String city = rs.getString("city");
                String state = rs.getString("state");
                State state1 = State.fromName(state);
                int infected = rs.getInt("infected");
                int deaths = rs.getInt("deaths");
                double icuRatio = rs.getDouble("icu_ratio");
                String date = rs.getString("date");
                LocalDate date1 = LocalDate.parse(date);

                BulletinDTO bulletinDTO = new BulletinDTO(id, city, state1, infected, deaths, icuRatio, date1);
                bulletinDTOS.add(bulletinDTO);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bulletinDTOS;
    }
}
