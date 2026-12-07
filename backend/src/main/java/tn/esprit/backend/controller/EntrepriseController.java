package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDTO addEntreprise(@RequestBody EntrepriseDTO entreprise) {
        Entreprise savedEntreprise = entrepriseService.addEntreprise(toEntity(entreprise));
        return toDTO(savedEntreprise);
    }

    @PutMapping("/update")
    public EntrepriseDTO updateEntreprise(@RequestBody EntrepriseDTO entreprise) {
        Entreprise updatedEntreprise = entrepriseService.updateEntreprise(toEntity(entreprise));
        return toDTO(updatedEntreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseDTO getEntrepriseById(@PathVariable Long id) {
        return toDTO(entrepriseService.getEntrepriseById(id));
    }

    @GetMapping("/all")
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseService.getAllEntreprises().stream()
                .map(this::toDTO)
                .toList();
    }

    private EntrepriseDTO toDTO(Entreprise entreprise) {
        if (entreprise == null) {
            return null;
        }
        return new EntrepriseDTO(entreprise.getId(), entreprise.getNom(), entreprise.getAdresse());
    }

    private Entreprise toEntity(EntrepriseDTO entreprise) {
        if (entreprise == null) {
            return null;
        }
        Entreprise entity = new Entreprise();
        entity.setId(entreprise.getId());
        entity.setNom(entreprise.getNom());
        entity.setAdresse(entreprise.getAdresse());
        return entity;
    }
}
