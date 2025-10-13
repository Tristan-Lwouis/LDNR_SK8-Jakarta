package services;

import db.Crudable;
import db.DBConnector;
import entities.Entity;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author Herbert Caffarel
 * @param <T>
 */
public abstract class Service<T extends Entity> implements Crudable<T> {

    protected Connection connection = DBConnector.getConnection();
    protected String table;
    protected String idField;

    public Service(String table, String idField) {
        this.table = table;
        this.idField = idField;
    }

    protected abstract T createInstance(ResultSet rs) throws SQLException;

    protected abstract void create(T obj);

    protected abstract void update(T obj);

    @Override
    public int count() throws RuntimeException {
        int count = 0;
        String sql = "SELECT COUNT(*) AS total FROM " + table;
        try (var stmt = connection.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            if (rs.first()) {
                count = rs.getInt("total");
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return count;
    }

    @Override
    public Collection<T> list() throws RuntimeException {
        ArrayList<T> list = new ArrayList<>();
        String sql = "SELECT * FROM " + table;
        try (var stmt = connection.prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(createInstance(rs));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
        return list;
    }

    @Override
    public void persist(T obj) {
        if (obj.isNew()) {
            create(obj);
        } else {
            update(obj);
        }
    }

    @Override
    public void delete(T obj) throws RuntimeException {
        delete(obj.getId());
    }

    public void delete(long id) throws RuntimeException {
        String sql = "DELETE FROM " + table + " WHERE " + idField + "=?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

    @Override
    public T read(long id) throws RuntimeException {
        T obj = null;
        String sql = "SELECT * FROM " + table + " WHERE " + idField + "=?";
        try (var stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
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
