/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import entities.Skater;
import java.util.Objects;

/**
 *
 * @author Auriane Mignon
 */
public class DTOSkater {

    private long id_skater;
    private String pseudo;
    private String email;
    private String password;
    private String imageUrl;
    private Integer statusSkater;

    public DTOSkater(Skater skater) {
        this.id_skater = skater.getId();
        this.pseudo = skater.getPseudo();
        this.email = skater.getEmail();
        this.password = skater.getPassword();
        this.imageUrl = skater.getImageUrl();
        this.statusSkater = skater.getStatusSkater();
    }

    public DTOSkater() {

    }

    public long getId_skater() {
        return id_skater;
    }

    public void setId_skater(long id_skater) {
        this.id_skater = id_skater;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Integer getStatusSkater() {
        return statusSkater;
    }

    public void setStatusSkater(Integer statusSkater) {
        this.statusSkater = statusSkater;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + (int) (this.id_skater ^ (this.id_skater >>> 32));
        hash = 37 * hash + Objects.hashCode(this.pseudo);
        hash = 37 * hash + Objects.hashCode(this.email);
        hash = 37 * hash + Objects.hashCode(this.password);
        hash = 37 * hash + Objects.hashCode(this.imageUrl);
        hash = 37 * hash + Objects.hashCode(this.statusSkater);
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
        final DTOSkater other = (DTOSkater) obj;
        if (this.id_skater != other.id_skater) {
            return false;
        }
        if (!Objects.equals(this.pseudo, other.pseudo)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        if (!Objects.equals(this.password, other.password)) {
            return false;
        }
        if (!Objects.equals(this.imageUrl, other.imageUrl)) {
            return false;
        }
        return Objects.equals(this.statusSkater, other.statusSkater);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DTOSkater{");
        sb.append("id_skater=").append(id_skater);
        sb.append(", pseudo=").append(pseudo);
        sb.append(", email=").append(email);
        sb.append(", password=").append(password);
        sb.append(", imageUrl=").append(imageUrl);
        sb.append(", statusSkater=").append(statusSkater);
        sb.append('}');
        return sb.toString();
    }

}
