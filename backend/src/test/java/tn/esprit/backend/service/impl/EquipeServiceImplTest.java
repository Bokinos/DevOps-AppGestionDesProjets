package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;
    @Mock
    private EntrepriseRepository entrepriseRepository;
    @Mock
    private ProjetRepository projetRepository;
    @InjectMocks
    private EquipeServiceImpl service;

    @Test
    void addsAndUpdatesEquipeWithAndWithoutEntreprise() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(3L);
        when(entrepriseRepository.getReferenceById(3L)).thenReturn(entreprise);
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Equipe added = service.addEquipe(new EquipeDTO(null, "Alpha", "Dev", 3L));
        Equipe updated = service.updateEquipe(new EquipeDTO(5L, "Beta", "QA", null));

        assertEquals("Alpha", added.getNom());
        assertSame(entreprise, added.getEntreprise());
        assertEquals(5L, updated.getId());
        assertEquals("Beta", updated.getNom());
        assertNull(updated.getEntreprise());
        verify(entrepriseRepository).getReferenceById(3L);
        verify(equipeRepository, times(2)).save(any(Equipe.class));
    }

    @Test
    void findsListsAssignsAndDeletesEquipes() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        Entreprise entreprise = new Entreprise();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());
        when(entrepriseRepository.findById(3L)).thenReturn(Optional.of(entreprise));
        when(projetRepository.findById(4L)).thenReturn(Optional.of(projet));
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));
        when(equipeRepository.findByEntrepriseId(3L)).thenReturn(List.of(equipe));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.getEquipeById(1L));
        assertNull(service.getEquipeById(2L));
        assertEquals(List.of(equipe), service.getAllEquipes());
        assertEquals(List.of(equipe), service.getEquipesByEntreprise(3L));
        assertSame(equipe, service.assignEquipeToEntreprise(1L, 3L));
        assertSame(entreprise, equipe.getEntreprise());
        assertSame(equipe, service.assignEquipeToProjet(1L, 4L));
        assertEquals(List.of(projet), equipe.getProjets());
        service.deleteEquipe(1L);

        verify(equipeRepository, times(3)).findById(1L);
        verify(equipeRepository).findById(2L);
        verify(equipeRepository).findAll();
        verify(equipeRepository).findByEntrepriseId(3L);
        verify(equipeRepository, times(2)).save(equipe);
        verify(equipeRepository).deleteById(1L);
        verify(entrepriseRepository).findById(3L);
        verify(projetRepository).findById(4L);
    }
}
