/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import entities.Vote;
import java.util.Objects;
import services.SkaterService;
import services.TrickService;

/**
 *
 * @author Auriane Mignon
 */
public class DTOVote {

    private boolean vote;
    private DTOSkater Skater;
    private DTOTrick Trick;

    public DTOVote(Vote vote) {
        this.vote = vote.isVote();
        this.Trick = new DTOTrick(new TrickService().read(vote.getId_trick()));
        this.Skater = new DTOSkater(new SkaterService().read(vote.getId_skater()));
    }

    public boolean isVote() {
        return vote;
    }

    public void setVote(boolean vote) {
        this.vote = vote;
    }

    public DTOSkater getSkater() {
        return Skater;
    }

    public void setSkater(DTOSkater Skater) {
        this.Skater = Skater;
    }

    public DTOTrick getTrick() {
        return Trick;
    }

    public void setTrick(DTOTrick Trick) {
        this.Trick = Trick;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 13 * hash + (this.vote ? 1 : 0);
        hash = 13 * hash + Objects.hashCode(this.Skater);
        hash = 13 * hash + Objects.hashCode(this.Trick);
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
        final DTOVote other = (DTOVote) obj;
        if (this.vote != other.vote) {
            return false;
        }
        if (!Objects.equals(this.Skater, other.Skater)) {
            return false;
        }
        return Objects.equals(this.Trick, other.Trick);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DTOVote{");
        sb.append("vote=").append(vote);
        sb.append(", Skater=").append(Skater);
        sb.append(", Trick=").append(Trick);
        sb.append('}');
        return sb.toString();
    }

}
