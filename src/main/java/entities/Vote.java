/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.Objects;

/**
 *
 * @author Auriane Mignon
 */
public class Vote extends Entity {

    private Long id_vote;
    private Long id_skater;
    private Long id_trick;

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 73 * hash + Objects.hashCode(this.id_vote);
        hash = 73 * hash + Objects.hashCode(this.id_skater);
        hash = 73 * hash + Objects.hashCode(this.id_trick);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Vote other = (Vote) obj;
        if (!Objects.equals(this.id_vote, other.id_vote)) {
            return false;
        }
        if (!Objects.equals(this.id_skater, other.id_skater)) {
            return false;
        }
        return Objects.equals(this.id_trick, other.id_trick);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vote{");
        sb.append("id_vote=").append(id_vote);
        sb.append(", id_skater=").append(id_skater);
        sb.append(", id_trick=").append(id_trick);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public Long getId() {
        return id_vote;
    }

    @Override
    public void setId(Long id) {
        this.id_vote = id;
    }

    public Long getId_vote() {
        return id_vote;
    }

    public void setId_vote(Long id_vote) {
        this.id_vote = id_vote;
    }

    public Long getId_skater() {
        return id_skater;
    }

    public void setId_skater(Long id_skater) {
        this.id_skater = id_skater;
    }

    public Long getId_trick() {
        return id_trick;
    }

    public void setId_trick(Long id_trick) {
        this.id_trick = id_trick;
    }

}
