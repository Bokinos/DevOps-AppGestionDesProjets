package tn.esprit.backend.service;

import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;

import java.util.List;

public interface IProjetService {
    Projet addProjet(ProjetDTO projet);
    Projet updateProjet(ProjetDTO projet);
    void deleteProjet(Long id);
    Projet getProjetById(Long id);
    List<Projet> getAllProjets();
}
