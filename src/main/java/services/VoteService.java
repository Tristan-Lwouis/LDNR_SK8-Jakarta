/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import entities.Vote;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Auriane Mignon
 */
public class VoteService extends Service<Vote> {

    //todo : es ce qu'il y a vraiment besoin d'un service pour les votes ?
    public VoteService(String table, String idField) {
        super(table, idField);
    }

    @Override
    protected Vote createInstance(ResultSet rs) throws SQLException {
        Vote v = new Vote();
        v.setId_vote(rs.getLong("id_vote"));
        v.setId_skater(rs.getLong("id_skater"));
        v.setId_trick(rs.getLong("id_trick"));
        return v;
    }

    @Override
    protected void create(Vote obj) {
        String sql = "INSERT INTO vote (id_vote, id_skater, id_trick)"
                + " VALUES (?, ?, ?)";
        try {
            var stmt = connection.prepareStatement(
                    sql, // Requête à exécuter
                    Statement.RETURN_GENERATED_KEYS //récupérer la clé générée par la DB
            );
            stmt.setLong(1, obj.getId_vote());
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

    @Override
    protected void update(Vote obj) {
        try {
            String sql = "UPDATE vote SET id_skater=?, id_trick=?, "
                    + " WHERE id_vote=?";
            var stmt = connection.prepareStatement(sql);
            stmt.setLong(1, obj.getId_skater());
            stmt.setLong(2, obj.getId_trick());
            stmt.setLong(3, obj.getId_vote());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }
}
