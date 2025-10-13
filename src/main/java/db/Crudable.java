/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import entities.Entity;
import java.util.Collection;

/**
 *
 * @author Auriane Mignon
 */
public interface Crudable<T extends Entity> {

    /**
     * Persiste obj dans la DB.
     *
     * @param obj
     */
    void persist(T obj);

    void delete(T obj);

    T read(long id);

    int count();

    Collection<T> list();
}
