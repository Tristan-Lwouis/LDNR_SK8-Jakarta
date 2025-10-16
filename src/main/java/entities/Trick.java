/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import services.ServiceFactory;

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
    private Long id_skater;
    //todo : es ce que le "format" Date.sql correspond a ce qu'on a besoin ?
    private Date creationDate;
    //Attributs qui ne sont pas dans la BDD (oui on aurait du faire des DTO)
    private int upVotes;
    private int downVotes;

    @Override
    public Long getId() {
        return id_trick;
    }

    @Override
    public void setId(Long id) {
        this.id_trick = id;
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

    public Long getId_skater() {
        return id_skater;
    }

    public void setId_skater(Long id_skater) {
        this.id_skater = id_skater;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public int getUpVotes() {
        return upVotes;
    }

    public void setUpVotes(int upVotes) {
        this.upVotes = upVotes;
    }

    public int getDownVotes() {
        return downVotes;
    }

    public void setDownVotes(int downVotes) {
        this.downVotes = downVotes;
    }

    public Skater getSkater() {
        return ServiceFactory.getSkaterService().read(id_skater);
    }

    public int getVoteUp() {
        return ServiceFactory.getVoteService().nbVoteByTrick(true, id_trick);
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
        StringBuilder sb = new StringBuilder();
        sb.append("Trick{");
        sb.append("id_trick=").append(id_trick);
        sb.append(", title=").append(title);
        sb.append(", description=").append(description);
        sb.append(", videoUrl=").append(videoUrl);
        sb.append(", id_skater=").append(id_skater);
        sb.append('}');
        return sb.toString();
    }

}
