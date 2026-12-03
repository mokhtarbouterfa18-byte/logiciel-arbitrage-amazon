package fr.mokhtar.arbitrage.repository;


import fr.mokhtar.arbitrage.model.Produit;
import fr.mokhtar.arbitrage.model.Statut;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class ProduitRepositoryTest {

    @Autowired
    private ProduitRepository produitRepository;

    private Produit creerProduitValide() {
        Produit produit = new Produit();
        produit.setNom("Nutella 750g");
        produit.setCodeEan("3017620422003");
        produit.setMagasin("Leclerc");
        produit.setDateAchat(LocalDate.of(2026, 11, 28));
        produit.setPrixAchat(new BigDecimal("4.99"));
        produit.setPrixVenteEstime(new BigDecimal("12.90"));
        produit.setFraisFba(new BigDecimal("3.20"));
        produit.setFraisTransportStockage(new BigDecimal("0.80"));
        produit.setUnitesAchetees(10);
        return produit;
    }

    @Test
    void enregistrerPuisRelire() {
        Produit produit = creerProduitValide();
        Produit enregistre = produitRepository.save(produit);

        assertNotNull(enregistre.getId());
        Produit relu = produitRepository.findById(enregistre.getId()).orElseThrow();
        assertEquals("Nutella 750g", relu.getNom());
    }

    @Test
    void trouverParStatut(){
        Produit produit = creerProduitValide();
        produit.setStatut(Statut.ENVOYE);
        produitRepository.save(produit);

        List<Produit> listProduit = produitRepository.findByStatut(Statut.ENVOYE);
        assertEquals(1, listProduit.size());
        assertEquals("Nutella 750g", listProduit.get(0).getNom());

    }

    @Test
    void refuserPrixAchatNul(){
        Produit produit = creerProduitValide();
        produit.setPrixAchat(BigDecimal.ZERO);
        assertThrows(DataIntegrityViolationException.class, () -> produitRepository.saveAndFlush(produit));
        
    }

}
