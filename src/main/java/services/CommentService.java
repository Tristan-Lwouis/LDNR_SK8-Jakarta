/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import entities.Comment;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author Auriane Mignon
 */
public class CommentService extends Service<Comment> {

    public CommentService() {
        super("comment", "id_comment");
    }

    @Override
    protected Comment createInstance(ResultSet rs) throws SQLException {
        Comment c = new Comment();
        c.setId_comment(rs.getInt("id_comment"));
        c.setContent(rs.getString("content"));
        c.setStatusCom(rs.getInt("statusCom"));
        c.setId_skater(rs.getInt("id_skater"));
        c.setId_trick(rs.getInt("id_trick"));
        return c;
    }

    @Override
    protected void create(Comment obj) {
        String sql = "INSERT INTO comment (content, statusCom, id_skater, id_trick)"
                + " VALUES (?, ?, ?, ?)";
        try {
            var stmt = connection.prepareStatement(
                    sql, // Requête à exécuter
                    Statement.RETURN_GENERATED_KEYS //récupérer la clé générée par la DB
            );
            stmt.setString(1, obj.getContent());
            stmt.setInt(2, obj.getStatusCom());
            stmt.setLong(3, obj.getId_skater());
            stmt.setLong(4, obj.getId_trick());
            stmt.executeUpdate();
            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.first()) {
                obj.setId_comment(keys.getInt(1));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    @Override
    protected void update(Comment obj) {
        try {
            String sql = "UPDATE comment SET content=?, statusCom=?, id_skater=?, id_trick=? "
                    + "WHERE id_comment=?";
            var stmt = connection.prepareStatement(sql);
            stmt.setString(1, obj.getContent());
            stmt.setInt(2, obj.getStatusCom());
            stmt.setLong(3, obj.getId_skater());
            stmt.setLong(4, obj.getId_trick());
            stmt.setLong(5, obj.getId_comment());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    public Comment getCommentById(int id) {

        Comment obj = null;
        String sql = "SELECT * FROM " + table + " WHERE id_comment = ?";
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

    public List<Comment> readCommentsBySkater(long skaterId) {
        List<Comment> comments = new ArrayList<>();
        String sql = "SELECT * FROM comment WHERE id_skater = ?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, skaterId);
            var rs = stmt.executeQuery();
            while (rs.next()) {
                comments.add(createInstance(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return comments;
    }

    public Collection<Comment> listByTrick(long trickId) throws RuntimeException {
        ArrayList<Comment> list = new ArrayList<>();
        String sql = "SELECT * FROM " + table + " WHERE id_trick=?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, trickId);
            var rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(createInstance(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return list;
    }
}
