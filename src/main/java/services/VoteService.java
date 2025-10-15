/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import db.DBConnector;
import entities.Vote;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Auriane Mignon
 */
public class VoteService {

    protected Connection connection = DBConnector.getConnection();
    //todo : es ce qu'il y a vraiment besoin d'un service pour les votes ?
    //Je pense pour pouvoir créer la valeur de vote en + ou - (normalement pas d'update je pense par contre)

    public VoteService() {
    }

    public Vote createInstance(ResultSet rs) throws SQLException {
        Vote v = new Vote();
        v.setVote(rs.getBoolean("vote"));
        v.setId_skater(rs.getLong("id_skater"));
        v.setId_trick(rs.getLong("id_trick"));
        return v;
    }

    public void create(Vote obj) {
        String sql = "INSERT INTO vote (vote, id_skater, id_trick)"
                + " VALUES (?, ?, ?)";
        try {
            var stmt = connection.prepareStatement(
                    sql, // Requête à exécuter
                    Statement.RETURN_GENERATED_KEYS //récupérer la clé générée par la DB
            );
            stmt.setBoolean(1, obj.isVote());
            stmt.setLong(2, obj.getId_skater());
            stmt.setLong(3, obj.getId_trick());

            stmt.executeUpdate();
            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.first()) {
                obj.setId_trick(keys.getLong(1));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    public void update(Vote obj) {
        try {
            String sql = "UPDATE vote SET id_skater=?, id_trick=?, "
                    + " WHERE id_vote=?";
            var stmt = connection.prepareStatement(sql);
            stmt.setLong(1, obj.getId_skater());
            stmt.setLong(2, obj.getId_trick());
            stmt.setBoolean(3, obj.isVote());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    //retourne un Vote à partir de l'id d'un skater et celui d'un trick pour savoir s'il est + ou -
    public Vote readByIdSkaterAndIdTrick(long id_skater, long id_trick) throws RuntimeException {
        Vote obj = null;
        String sql = "SELECT * FROM vote WHERE id_skater=? AND id_trick=?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id_skater);
            stmt.setLong(2, id_trick);
            var rs = stmt.executeQuery();
            if (rs.first()) {
                obj = createInstance(rs);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return obj;
    }

    public int countTotalByIdTrick(long id_trick) throws RuntimeException {
        int count = 0;
        String sql = "SELECT COUNT(*) AS total FROM vote WHERE id_trick=?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id_trick);
            var rs = stmt.executeQuery();
            if (rs.first()) {
                count = rs.getInt("total");
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return count;
    }

    //retourne un total de votes + à partir de l'id d'un trick en considérant true comme positif
    public int countPositivesByIdTrick(long id_trick) throws RuntimeException {
        int count = 0;
        String sql = "SELECT COUNT(*) AS total FROM vote WHERE id_trick=? AND vote=TRUE";
        try (var stmt = connection.prepareStatement(sql)) {;
            stmt.setLong(1, id_trick);
            var rs = stmt.executeQuery();
            if (rs.first()) {
                count = rs.getInt("total");
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return count;
    }

    //retourne un total de votes + à partir de l'id d'un trick en considérant false comme negatif
    public int countNegativesByIdTrick(long id_trick) throws RuntimeException {
        int count = 0;
        String sql = "SELECT COUNT(*) AS total FROM vote WHERE id_trick=? AND vote=FALSE";
        try (var stmt = connection.prepareStatement(sql)) {;
            stmt.setLong(1, id_trick);
            var rs = stmt.executeQuery();
            if (rs.first()) {
                count = rs.getInt("total");
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return count;
    }
}
