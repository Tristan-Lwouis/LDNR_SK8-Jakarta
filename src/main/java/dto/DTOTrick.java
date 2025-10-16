/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import entities.Trick;
import java.sql.Date;
import java.util.Objects;
import services.SkaterService;

/**
 *
 * @author Auriane Mignon
 */
public class DTOTrick {

    private Long id_trick;
    private String title;
    private String description;
    private String videoUrl;
    private Date creationDate;
    private DTOSkater Skater;

    public DTOTrick(Trick trick) {
        this.id_trick = trick.getId();
        this.title = trick.getTitle();
        this.description = trick.getDescription();
        this.videoUrl = trick.getVideoUrl();
        this.creationDate = trick.getCreationDate();
        this.Skater = new DTOSkater(new SkaterService().read(trick.getId_trick()));
    }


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

    public DTOSkater getSkater() {
        return Skater;
    }

    public void setSkater(DTOSkater Skater) {
        this.Skater = Skater;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 97 * hash + Objects.hashCode(this.id_trick);
        hash = 97 * hash + Objects.hashCode(this.title);
        hash = 97 * hash + Objects.hashCode(this.description);
        hash = 97 * hash + Objects.hashCode(this.videoUrl);
        hash = 97 * hash + Objects.hashCode(this.creationDate);
        hash = 97 * hash + Objects.hashCode(this.Skater);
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
        final DTOTrick other = (DTOTrick) obj;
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
        return Objects.equals(this.Skater, other.Skater);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DTOTrick{");
        sb.append("id_trick=").append(id_trick);
        sb.append(", title=").append(title);
        sb.append(", description=").append(description);
        sb.append(", videoUrl=").append(videoUrl);
        sb.append(", creationDate=").append(creationDate);
        sb.append(", Skater=").append(Skater);
        sb.append('}');
        return sb.toString();
    }

}
