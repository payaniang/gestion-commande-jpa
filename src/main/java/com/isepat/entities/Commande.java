package com.isepat.entities;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "commande")
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_commande")
    private LocalDate dateCommande;

    private String statut;

    @Column(name = "montant_total")
    private double montantTotal;

    @ManyToMany
    @JoinTable(
            name = "commande_produit",
            joinColumns = @JoinColumn(name = "commande_id"),
            inverseJoinColumns = @JoinColumn(name = "produit_id")
    )
    private List<Produit> produits = new ArrayList<>();

    // Constructeurs
    public Commande() {
        this.dateCommande = LocalDate.now();
        this.statut = "EN_ATTENTE";
        this.montantTotal = 0.0;
    }

    public Commande(String statut) {
        this();
        this.statut = statut;
    }

    public Commande(LocalDate dateCommande, String statut) {
        this.dateCommande = dateCommande;
        this.statut = statut;
        this.montantTotal = 0.0;
    }

    // Méthodes pour gérer les produits
    public void ajouterProduit(Produit produit) {
        if (!produits.contains(produit)) {
            produits.add(produit);
            produit.getCommandes().add(this);
            montantTotal += produit.getPrix();
        }
    }

    public void retirerProduit(Produit produit) {
        if (produits.contains(produit)) {
            produits.remove(produit);
            produit.getCommandes().remove(this);
            montantTotal -= produit.getPrix();
        }
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDate dateCommande) {
        this.dateCommande = dateCommande;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void setProduits(List<Produit> produits) {
        this.produits = produits;
        // Recalculer le montant total
        this.montantTotal = produits.stream()
                .mapToDouble(Produit::getPrix)
                .sum();
    }

    @Override
    public String toString() {
        return "Commande{" +
                "id=" + id +
                ", dateCommande=" + dateCommande +
                ", statut='" + statut + '\'' +
                ", montantTotal=" + montantTotal +
                ", produits=" + produits.size() +
                '}';
    }
}