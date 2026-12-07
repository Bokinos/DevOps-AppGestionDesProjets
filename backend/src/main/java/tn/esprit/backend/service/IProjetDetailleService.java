package tn.esprit.backend.service;

import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;

import java.util.List;

public interface IProjetDetailleService {
    ProjetDetaille addProjetDetaille(ProjetDetailleDTO projetDetaille);
    ProjetDetaille updateProjetDetaille(ProjetDetailleDTO projetDetaille);
    void deleteProjetDetaille(Long id);
    ProjetDetaille getProjetDetailleById(Long id);
    List<ProjetDetaille> getAllProjetsDetailles();
    List<ProjetDetaille> getProjetDetaillesByProjet(Long projetId);
    ProjetDetaille assignProjetDetailleToProjet(Long projetDetailleId, Long projetId);
}
