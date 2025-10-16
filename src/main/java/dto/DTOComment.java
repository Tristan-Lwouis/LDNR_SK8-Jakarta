/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import entities.Comment;
import java.util.Objects;
import services.SkaterService;
import services.TrickService;

/**
 *
 * @author Auriane Mignon
 */
public class DTOComment {
    private long id_comment;
    private String content;
    private int statusCom;
    private DTOTrick Trick;
    private DTOSkater Skater;

    public DTOComment() {

    }

    public DTOComment(Comment comment) {
        this.id_comment = comment.getId();
        this.content = comment.getContent();
        this.statusCom = comment.getStatusCom();
        this.Trick = new DTOTrick(new TrickService().read(comment.getId_trick()));
        this.Skater = new DTOSkater(new SkaterService().read(comment.getId_skater()));
    }

    public long getId_comment() {
        return id_comment;
    }

    public void setId_comment(long id_comment) {
        this.id_comment = id_comment;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getStatusCom() {
        return statusCom;
    }

    public void setStatusCom(int statusCom) {
        this.statusCom = statusCom;
    }

    public DTOTrick getTrick() {
        return Trick;
    }

    public void setTrick(DTOTrick Trick) {
        this.Trick = Trick;
    }

    public DTOSkater getSkater() {
        return Skater;
    }

    public void setSkater(DTOSkater Skater) {
        this.Skater = Skater;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + (int) (this.id_comment ^ (this.id_comment >>> 32));
        hash = 79 * hash + Objects.hashCode(this.content);
        hash = 79 * hash + this.statusCom;
        hash = 79 * hash + Objects.hashCode(this.Trick);
        hash = 79 * hash + Objects.hashCode(this.Skater);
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
        final DTOComment other = (DTOComment) obj;
        if (this.id_comment != other.id_comment) {
            return false;
        }
        if (this.statusCom != other.statusCom) {
            return false;
        }
        if (!Objects.equals(this.content, other.content)) {
            return false;
        }
        if (!Objects.equals(this.Trick, other.Trick)) {
            return false;
        }
        return Objects.equals(this.Skater, other.Skater);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DTOComment{");
        sb.append("id_comment=").append(id_comment);
        sb.append(", content=").append(content);
        sb.append(", statusCom=").append(statusCom);
        sb.append(", Trick=").append(Trick);
        sb.append(", Skater=").append(Skater);
        sb.append('}');
        return sb.toString();
    }

}
