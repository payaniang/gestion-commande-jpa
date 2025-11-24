package com.isepat.entities;

import javax.persistence.*;

@Entity
@Table(name = "profil")
public class Profil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String bio;

    @Column(length = 20)
    private String telephone;

    private String photo;

    // Constructeurs
    public Profil() {}

    public Profil(String bio, String telephone) {
        this.bio = bio;
        this.telephone = telephone;
    }

    public Profil(String bio, String telephone, String photo) {
        this.bio = bio;
        this.telephone = telephone;
        this.photo = photo;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    @Override
    public String toString() {
        return "Profil{" +
                "id=" + id +
                ", bio='" + bio + '\'' +
                ", telephone='" + telephone + '\'' +
                ", photo='" + photo + '\'' +
                '}';
    }
}