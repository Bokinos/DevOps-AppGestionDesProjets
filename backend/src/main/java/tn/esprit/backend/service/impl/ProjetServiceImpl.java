package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService {

    ProjetRepository projetRepository;

    @Override
    public Projet addProjet(ProjetDTO projetDTO) {
        return projetRepository.save(toEntity(projetDTO));
    }

    @Override
    public Projet updateProjet(ProjetDTO projetDTO) {
        return projetRepository.save(toEntity(projetDTO));
    }

    @Override
    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);
    }

    @Override
    public Projet getProjetById(Long id) {
        return projetRepository.findById(id).orElse(null);
    }

    @Override
    public List<Projet> getAllProjets() {
        return projetRepository.findAll();
    }

    private Projet toEntity(ProjetDTO projetDTO) {
        Projet projet = new Projet();
        projet.setId(projetDTO.getId());
        projet.setSujet(projetDTO.getSujet());
        return projet;
    }
}
