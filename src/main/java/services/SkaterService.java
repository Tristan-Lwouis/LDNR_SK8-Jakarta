/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import entities.Comment;
import entities.Skater;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author Auriane Mignon
 */
public class SkaterService extends Service<Skater> {

    public SkaterService() {
        super("skater", "id_skater");
    }

    /* public SkaterService() {
        super(table, idField);
    }*/
    protected Skater createInstance(ResultSet rs) throws SQLException {
        Skater s = new Skater();
        s.setId_skater(rs.getInt("id_skater"));
        s.setPseudo(rs.getString("pseudo"));
        s.setEmail(rs.getString("email"));
        s.setPassword(rs.getString("password"));
        s.setImageUrl(rs.getString("imageUrl"));
        s.setStatusSkater(rs.getInt("statusSkater"));
        return s;
    }

    @Override
    //Hachage du mdp au moment de la création du skater en BDD
    public void create(Skater obj) throws RuntimeException {

        // Hashage du mot de passe
        String hashPwd = BCrypt.hashpw(obj.getPassword(), BCrypt.gensalt(12));

        String sql = "INSERT INTO skater (pseudo, email, password, imageUrl, statusSkater)"
                + " VALUES (?, ?, ?, ?, ?)";
        try {
            var stmt = connection.prepareStatement(
                    sql, // Requête à exécuter
                    Statement.RETURN_GENERATED_KEYS //récupérer la clé générée par la DB
            );
            stmt.setString(1, obj.getPseudo());
            stmt.setString(2, obj.getEmail());
            stmt.setString(3, hashPwd);
            stmt.setString(4, obj.getImageUrl());
            stmt.setInt(5, obj.getStatusSkater());
            stmt.executeUpdate();
            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.first()) {
                obj.setId_skater(keys.getInt(1));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    @Override
    public void update(Skater obj) throws RuntimeException {

        // Hashage du mot de passe
        String hashPwd = BCrypt.hashpw(obj.getPassword(), BCrypt.gensalt(12));

        try {
            String sql = "UPDATE skater SET pseudo=?, email=?, password=?, imageUrl=?, statusSkater=? "
                    + "WHERE id_skater=?";
            var stmt = connection.prepareStatement(sql);
            stmt.setString(1, obj.getPseudo());
            stmt.setString(2, obj.getEmail());
            stmt.setString(3, hashPwd);
            stmt.setString(4, obj.getImageUrl());
            stmt.setInt(5, obj.getStatusSkater());
            stmt.setLong(6, obj.getId_skater());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    public Skater read(String email) {
        Skater obj = null;
        String sql = "SELECT * FROM " + table + " WHERE email=?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {                                //change first by next pour parcourir tout le ableau
                    obj = createInstance(rs);
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return obj;
    }

    public Skater getSkaterById(int id) {

        Skater obj = null;
        String sql = "SELECT * FROM " + table + " WHERE id_skater = ?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            var rs = stmt.executeQuery();
            if (rs.first()) {
                obj = createInstance(rs);
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return obj;

    }
}
