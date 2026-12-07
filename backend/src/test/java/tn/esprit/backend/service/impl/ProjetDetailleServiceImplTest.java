package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository detailleRepository;
    @Mock
    private ProjetRepository projetRepository;
    @InjectMocks
    private ProjetDetailleServiceImpl service;

    @Test
    void addsAndUpdatesDetailleWithAndWithoutProjet() {
        Projet projet = new Projet();
        projet.setId(7L);
        when(projetRepository.getReferenceById(7L)).thenReturn(projet);
        when(detailleRepository.save(any(ProjetDetaille.class))).thenAnswer(invocation -> invocation.getArgument(0));
        LocalDate date = LocalDate.of(2026, 1, 2);

        ProjetDetaille added = service.addProjetDetaille(
                new ProjetDetailleDTO(null, "Description", "Java", 12.5, date, 7L));
        ProjetDetaille updated = service.updateProjetDetaille(
                new ProjetDetailleDTO(4L, "Changed", "Kotlin", 14.0, date, null));

        assertEquals("Description", added.getDescription());
        assertEquals("Java", added.getTechnologie());
        assertEquals(12.5, added.getCoutProvisoire());
        assertEquals(date, added.getDateDebut());
        assertSame(projet, added.getProjet());
        assertEquals(4L, updated.getId());
        assertEquals("Changed", updated.getDescription());
        assertNull(updated.getProjet());
        verify(projetRepository).getReferenceById(7L);
        verify(detailleRepository, times(2)).save(any(ProjetDetaille.class));
    }

    @Test
    void findsListsAssignsAndDeletesDetaille() {
        ProjetDetaille detaille = new ProjetDetaille();
        detaille.setId(1L);
        Projet projet = new Projet();
        when(detailleRepository.findById(1L)).thenReturn(Optional.of(detaille));
        when(detailleRepository.findById(2L)).thenReturn(Optional.empty());
        when(detailleRepository.findAll()).thenReturn(List.of(detaille));
        when(detailleRepository.findByProjetId(3L)).thenReturn(List.of(detaille));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(detailleRepository.save(detaille)).thenReturn(detaille);

        assertSame(detaille, service.getProjetDetailleById(1L));
        assertNull(service.getProjetDetailleById(2L));
        assertEquals(List.of(detaille), service.getAllProjetsDetailles());
        assertEquals(List.of(detaille), service.getProjetDetaillesByProjet(3L));
        assertSame(detaille, service.assignProjetDetailleToProjet(1L, 3L));
        assertSame(projet, detaille.getProjet());
        service.deleteProjetDetaille(1L);

        verify(detailleRepository, times(2)).findById(1L);
        verify(detailleRepository).findById(2L);
        verify(detailleRepository).findAll();
        verify(detailleRepository).findByProjetId(3L);
        verify(detailleRepository).save(detaille);
        verify(detailleRepository).deleteById(1L);
        verify(projetRepository).findById(3L);
    }
}
