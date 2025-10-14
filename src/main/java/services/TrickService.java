/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import entities.Trick;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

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
        return t;
    }

    @Override
    public void create(Trick obj) throws RuntimeException {
        String sql = "INSERT INTO trick (title, description, videoUrl, creationDate, id_skater)"
                + " VALUES (?, ?, ?, ?, ?)";
        try {
            var stmt = connection.prepareStatement(
                    sql, // Requête à exécuter
                    Statement.RETURN_GENERATED_KEYS //récupérer la clé générée par la DB
            );
            stmt.setString(1, obj.getTitle());
            stmt.setString(2, obj.getDescription());
            stmt.setString(3, obj.getVideoUrl());
            stmt.setDate(4, obj.getCreationDate());
            stmt.setLong(5, obj.getId_skater());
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
}
