package tn.esprit.saber_aicha_4cce10.service.events;


import tn.esprit.saber_aicha_4cce10.entities.Client;
import tn.esprit.saber_aicha_4cce10.entities.Contrat;

public record ContratConfirmeEvent(Contrat contrat, Client client, String canal) {}