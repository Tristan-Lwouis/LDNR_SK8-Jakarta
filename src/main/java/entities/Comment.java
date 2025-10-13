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
public class Comment extends Entity {

    private long id_comment;
    private String content;
    private int statusCom;
    private long id_trick;
    private long id_skater;

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Comment{");
        sb.append("id_comment=").append(id_comment);
        sb.append(", content=").append(content);
        sb.append(", statusCom=").append(statusCom);
        sb.append(", id_trick=").append(id_trick);
        sb.append(", id_skater=").append(id_skater);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + (int) (this.id_comment ^ (this.id_comment >>> 32));
        hash = 53 * hash + Objects.hashCode(this.content);
        hash = 53 * hash + this.statusCom;
        hash = 53 * hash + (int) (this.id_trick ^ (this.id_trick >>> 32));
        hash = 53 * hash + (int) (this.id_skater ^ (this.id_skater >>> 32));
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
        final Comment other = (Comment) obj;
        if (this.id_comment != other.id_comment) {
            return false;
        }
        if (this.statusCom != other.statusCom) {
            return false;
        }
        if (this.id_trick != other.id_trick) {
            return false;
        }
        if (this.id_skater != other.id_skater) {
            return false;
        }
        return Objects.equals(this.content, other.content);
    }

    @Override
    public Long getId() {
        return id_comment;
    }

    @Override
    public void setId(Long id) {
        this.id_comment = id;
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

    public long getId_trick() {
        return id_trick;
    }

    public void setId_trick(long id_trick) {
        this.id_trick = id_trick;
    }

    public long getId_skater() {
        return id_skater;
    }

    public void setId_skater(long id_skater) {
        this.id_skater = id_skater;
    }
    
    

}
