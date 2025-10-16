/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import db.DBConnector;
import entities.Trick;
import entities.Vote;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Auriane Mignon
 */
public class VoteService {

    // ATTRIBUTS
    protected Connection connection = DBConnector.getConnection();

    // MÉTHODES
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

    public int nbVoteByTrick(boolean upOrDown, long id_trick) {
        String sql = "SELECT COUNT(*) AS total FROM vote WHERE vote = ? AND id_trick = ?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, upOrDown);
            stmt.setLong(2, id_trick);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erreur lors du comptage des votes : " + ex.getMessage(), ex);
        }
        return 0;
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

    public void attachVotesToTricks(ArrayList<Trick> tricks) throws SQLException {
        if (tricks == null || tricks.isEmpty()) return;

        // Collecte de tous les id_trick dans la liste de tricks récuperée depuis la BDD
        ArrayList<Long> ids = new ArrayList<>();
        for (Trick trick : tricks) {
            ids.add(trick.getId_trick());
        }
        // construction des query de la requete SQL (meme méthode que .toString())
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ids.size(); i++) {
            if (i > 0) sb.append(",");
            sb.append("?");
        } // donne ?,?,?,... n fois ou j'ai un id_trick
        String query = sb.toString();

        // Creation d'un map id -> (up, down)
        String sql = "SELECT id_trick, SUM(voteValue) AS up, COUNT(*) - SUM(voteValue) AS down FROM vote WHERE id_trick IN (" + query + ") GROUP BY id_trick;";
        Map<Long, int[]> hashMapVote = new HashMap<>();

        try (var ps = connection.prepareStatement(sql)) {
            int i = 1;
            for (Long id : ids) ps.setLong(i++, id);

            try (var rs = ps.executeQuery()) {
                while (rs.next()) {
                    long id_trick = rs.getLong("id_trick");
                    int up = rs.getInt("up");
                    int down = rs.getInt("down");

                    hashMapVote.put(id_trick, new int[]{ up, down });
                }
            }
        }

        // Réinjecter dans chaque Trick en fonction de l'id
        for (Trick trick : tricks) {
            int[] vote = hashMapVote.get(trick.getId_trick());
            //todo : pas nécessaire en théorie
            if (vote == null){
                trick.setUpVote(0);
                trick.setDownVote(0);
            } else {
                trick.setUpVote(vote[0]);
                trick.setDownVote(vote[1]);
               double calcul = ServiceFactory.getTrickService().getScoreTrick(trick);
               System.out.println("Calcul du trick : " + calcul);
               trick.setCalculVote(calcul);
            }
        }
    }
}
