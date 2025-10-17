/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import entities.Trick;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author Auriane Mignon
 */
public class TrickService extends Service<Trick> {

    public TrickService() {
        super("trick", "id_trick");
    }

    protected Trick createInstance(ResultSet rs) throws SQLException {
        Trick t = new Trick();
        t.setId_trick(rs.getLong("id_trick"));
        t.setTitle(rs.getString("title"));
        t.setDescription(rs.getString("description"));
        t.setVideoUrl(rs.getString("videoUrl"));
        t.setCreationDate(rs.getDate("creationDate"));
        t.setId_skater(rs.getLong("id_skater"));
        //todo : ajouter la date
        return t;
    }

    @Override
    public void create(Trick obj) throws RuntimeException {
        String sql = "INSERT INTO trick (title, description, videoUrl, id_skater)"
                + " VALUES (?, ?, ?, ?)";
        try {
            var stmt = connection.prepareStatement(
                    sql, // Requête à exécuter
                    Statement.RETURN_GENERATED_KEYS //récupérer la clé générée par la DB
            );
            stmt.setString(1, obj.getTitle());
            stmt.setString(2, obj.getDescription());
            stmt.setString(3, obj.getVideoUrl());
            stmt.setLong(4, obj.getId_skater());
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
    public void update(Trick obj) throws RuntimeException {
        try {
            String sql = "UPDATE trick SET title=?, description=?, videoUrl=?, creationDate=? "
                    + "id_skater=? WHERE id_trick=?";
            var stmt = connection.prepareStatement(sql);
            stmt.setString(1, obj.getTitle());
            stmt.setString(2, obj.getDescription());
            stmt.setString(3, obj.getVideoUrl());
            stmt.setDate(4, obj.getCreationDate());
            stmt.setLong(5, obj.getId_skater());
            stmt.setLong(6, obj.getId_trick());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    public ArrayList<Trick> getMonthTricks() throws SQLException {
        ArrayList<Trick> monthTricks = new ArrayList<>();
        String sql = "SELECT * FROM " + table + " ORDER BY creationDate DESC LIMIT 10";
        try (var stmt = connection.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            while (rs.next()) {
                monthTricks.add(createInstance(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return monthTricks;
    }

    public ArrayList<Trick> getTricksForPodium() throws SQLException {
        ArrayList<Trick> monthTricks = new ArrayList<>();
        String sql = "SELECT * FROM " + table;
        try (var stmt = connection.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            while (rs.next()) {
                monthTricks.add(createInstance(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return monthTricks;
    }

    public ArrayList<Trick> getListTricksBySkaterId(long idSkater) throws SQLException {
        ArrayList<Trick> myTricks = new ArrayList<>();
        String sql = "SELECT * FROM " + table + " WHERE id_skater=" + idSkater;
        try (var stmt = connection.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            while (rs.next()) {
                myTricks.add(createInstance(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return myTricks;
    }


    // Score sur 10 calculé pour un objet trick
    public double getScoreTrick(Trick trick) {
        double total = trick.getUpVote() + trick.getDownVote();
        if (total == 0) {
            return 0;
        } else {
            return (double) (trick.getUpVote() * 10) / total;
        }
    }
}
