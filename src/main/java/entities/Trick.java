/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import services.ServiceFactory;

import java.sql.Date;
import java.util.Arrays;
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
    private Double[] vote = new Double[]{0d,0d,0d};
    private int alredyVoted = 2; //0 negatif, 1 positif, 2 pas voté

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

    public Skater getSkater() {
        return ServiceFactory.getSkaterService().read(id_skater);
    }

    public double getUpVote() {
        return vote[0];
    }

    public double getDownVote() {
        return vote[1];
    }

    public String getUpVoteStr(){
        return vote[0].toString();
    }

    public String getDownVoteStr(){
        return vote[1].toString();
    }

    public void setUpVote(int voteUp) {
        if (this.vote == null) {
            this.vote = new Double[]{0d, 0d, 0d};
        }
        this.vote[0] = (double) voteUp;
    }

    public void setDownVote(int voteDown) {
        if (this.vote == null) {
            this.vote = new Double[]{0d, 0d, 0d};
        }
        this.vote[1] = (double) voteDown;
    }

    public void setCalculVote(double calculVote) {
        if (this.vote == null) {
            this.vote = new Double[]{0d, 0d, 0d};
        }
        this.vote[2] = calculVote;
    }

    public double getCalculVote(){
        return vote[2];
    }

    public void setAlredyVoted(int voteStatus){
        this.alredyVoted = voteStatus;
    }

    public int getAlredyVoted(){
        return alredyVoted;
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
        sb.append(", creationDate=").append(creationDate);
        sb.append(", vote=").append(Arrays.toString(vote));
        sb.append('}');
        return sb.toString();
    }

}
