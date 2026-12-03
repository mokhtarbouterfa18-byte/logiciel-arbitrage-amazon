package fr.mokhtar.arbitrage.repository;

import fr.mokhtar.arbitrage.model.Produit;
import fr.mokhtar.arbitrage.model.Statut;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByStatut(Statut statut);

}
