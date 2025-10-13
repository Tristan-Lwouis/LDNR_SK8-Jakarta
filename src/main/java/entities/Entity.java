/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;

/**
 *
 * @author Auriane Mignon
 */
public abstract class Entity implements Identifiable, Serializable {

    public boolean isNew() {
        return this.getId() == null;
    }

}
