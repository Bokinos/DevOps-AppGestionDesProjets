package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository repository;

    @InjectMocks
    private EntrepriseServiceImpl service;

    @Test
    void handlesEntrepriseCrudOperations() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Acme");
        when(repository.save(entreprise)).thenReturn(entreprise);
        when(repository.findById(1L)).thenReturn(Optional.of(entreprise));
        when(repository.findById(2L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(entreprise));

        assertSame(entreprise, service.addEntreprise(entreprise));
        assertSame(entreprise, service.updateEntreprise(entreprise));
        assertSame(entreprise, service.getEntrepriseById(1L));
        assertNull(service.getEntrepriseById(2L));
        assertEquals(List.of(entreprise), service.getAllEntreprises());
        service.deleteEntreprise(1L);

        verify(repository, times(2)).save(entreprise);
        verify(repository).findById(1L);
        verify(repository).findById(2L);
        verify(repository).findAll();
        verify(repository).deleteById(1L);
    }
}
