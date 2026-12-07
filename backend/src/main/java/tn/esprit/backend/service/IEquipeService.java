package tn.esprit.backend.service;

import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;

import java.util.List;

public interface IEquipeService {
    Equipe addEquipe(EquipeDTO equipe);
    Equipe updateEquipe(EquipeDTO equipe);
    void deleteEquipe(Long id);
    Equipe getEquipeById(Long id);
    List<Equipe> getAllEquipes();
    List<Equipe> getEquipesByEntreprise(Long entrepriseId);
    Equipe assignEquipeToEntreprise(Long equipeId, Long entrepriseId);
    Equipe assignEquipeToProjet(Long equipeId, Long projetId);
}
