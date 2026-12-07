package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository repository;
    @InjectMocks
    private ProjetServiceImpl service;

    @Test
    void handlesProjetCrudOperations() {
        Projet projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Migration");
        when(repository.save(any(Projet.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(repository.findById(1L)).thenReturn(Optional.of(projet));
        when(repository.findById(2L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(projet));

        Projet added = service.addProjet(new ProjetDTO(null, "New"));
        Projet updated = service.updateProjet(new ProjetDTO(1L, "Updated"));

        assertEquals("New", added.getSujet());
        assertEquals(1L, updated.getId());
        assertEquals("Updated", updated.getSujet());
        assertSame(projet, service.getProjetById(1L));
        assertNull(service.getProjetById(2L));
        assertEquals(List.of(projet), service.getAllProjets());
        service.deleteProjet(1L);

        verify(repository, times(2)).save(any(Projet.class));
        verify(repository).findById(1L);
        verify(repository).findById(2L);
        verify(repository).findAll();
        verify(repository).deleteById(1L);
    }
}
