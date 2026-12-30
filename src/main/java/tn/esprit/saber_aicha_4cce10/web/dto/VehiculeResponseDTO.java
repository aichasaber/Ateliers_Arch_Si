package tn.esprit.saber_aicha_4cce10.web.dto;

import java.util.List;
import tn.esprit.saber_aicha_4cce10.entities.CategorieVehicule;
import tn.esprit.saber_aicha_4cce10.entities.StatutVehicule;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        double prixJour,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements) { }