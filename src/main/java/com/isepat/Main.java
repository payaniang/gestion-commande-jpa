package com.isepat;

import com.isepat.entities.*;
import javax.persistence.*;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestion_commande_PU");
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            // Test Relation One-to-One
            System.out.println("=== TEST RELATION ONE-TO-ONE ===");
            Utilisateur user = new Utilisateur("Samba Gaye", "samba.gaye@isepat.edu.sn");
            Profil profil = new Profil("Développeur Front-end", "77 123 45 67");
            user.setProfil(profil);
            em.persist(user);
            System.out.println("Utilisateur créé: " + user);

            // Test Relation One-to-Many
            System.out.println("\n=== TEST RELATION ONE-TO-MANY ===");
            Categorie electronique = new Categorie("Électronique", "Appareils high-tech");
            Produit p1 = new Produit("Laptop HP", 899.99, 15);
            Produit p2 = new Produit("Souris sans fil", 29.99, 50);
            Produit p3 = new Produit("Clavier mécanique", 149.99, 20);

            electronique.ajouterProduit(p1);
            electronique.ajouterProduit(p2);
            electronique.ajouterProduit(p3);

            em.persist(electronique);
            System.out.println("Catégorie créée: " + electronique);

            transaction.commit();
            System.out.println("\n✅ Tous les tests ont réussi !");

        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("❌ Erreur: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}