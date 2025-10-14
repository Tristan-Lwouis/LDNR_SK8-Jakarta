/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.sql.Date;
import java.util.Objects;

/**
 *
 * @author Auriane Mignon
 */
public class Trick extends Entity {

    private Long id_trick;
    private String title;
    private String description;
    private String videoUrl;
    private Date creationDate;
    private Long id_skater;

    public Long getId_trick() {
        return id_trick;
    }

    public void setId_trick(Long id_trick) {
        this.id_trick = id_trick;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Long getId_skater() {
        return id_skater;
    }

    public void setId_skater(Long id_skater) {
        this.id_skater = id_skater;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 59 * hash + Objects.hashCode(this.id_trick);
        hash = 59 * hash + Objects.hashCode(this.title);
        hash = 59 * hash + Objects.hashCode(this.description);
        hash = 59 * hash + Objects.hashCode(this.videoUrl);
        hash = 59 * hash + Objects.hashCode(this.creationDate);
        hash = 59 * hash + Objects.hashCode(this.id_skater);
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
        final Trick other = (Trick) obj;
        if (!Objects.equals(this.title, other.title)) {
            return false;
        }
        if (!Objects.equals(this.description, other.description)) {
            return false;
        }
        if (!Objects.equals(this.videoUrl, other.videoUrl)) {
            return false;
        }
        if (!Objects.equals(this.id_trick, other.id_trick)) {
            return false;
        }
        if (!Objects.equals(this.creationDate, other.creationDate)) {
            return false;
        }
        return Objects.equals(this.id_skater, other.id_skater);
    }

    @Override
    public String toString() {
        return "Trick{" + "id_trick=" + id_trick + ", title=" + title + ", description=" + description + ", videoUrl=" + videoUrl + ", creationDate=" + creationDate + ", id_skater=" + id_skater + '}';
    }

    @Override
    public Long getId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void setId(Long id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

}
