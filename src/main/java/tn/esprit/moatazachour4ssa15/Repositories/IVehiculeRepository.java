package tn.esprit.moatazachour4ssa15.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.moatazachour4ssa15.Domain.CategorieVehicule;
import tn.esprit.moatazachour4ssa15.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    // By Naming Convensions
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence);

    // Using JPQL
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE v.categorie = :cat AND a.nom = :nomAgence")
    List<Vehicule> rechercheParCategorieEtNomAgence(@Param("cat") CategorieVehicule category, String nomAgence);

    // Since the vehicule has one agence MAX then it can be written like this
    @Query("SELECT v FROM Vehicule v WHERE v.categorie = :cat AND v.agence.nom = :nomAgence")
    List<Vehicule> rechercheParCategorieEtNomAgenceV2(@Param("cat") CategorieVehicule category, String nomAgence);

    // afficherListeDesVehiculesReserveeParUnClientAPartir
    @Query("SELECT v FROM Vehicule  v JOIN v.reservations res WHERE res.client.email = :email")
    List<Vehicule> getVehiculeWithEmailClient(@Param("email") String email);


}
