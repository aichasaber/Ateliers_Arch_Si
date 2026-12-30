package tn.esprit.saber_aicha_4cce10.service;
import java.util.List;
import tn.esprit.saber_aicha_4cce10.entities.Equipement;

public interface IEquipementService {
    Equipement create(Equipement equipement);
    Equipement findById(Long id);
    List<Equipement> findAll();
    Equipement update(Long id, Equipement equipement);
    void deleteById(Long id);
}