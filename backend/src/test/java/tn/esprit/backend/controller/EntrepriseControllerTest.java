package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService service;
    @InjectMocks
    private EntrepriseController controller;

    @Test
    void convertsDtosForCreateAndUpdate() {
        Entreprise saved = new Entreprise();
        saved.setId(8L);
        saved.setNom("Acme");
        saved.setAdresse("Main Street");
        when(service.addEntreprise(any(Entreprise.class))).thenReturn(saved);
        when(service.updateEntreprise(any(Entreprise.class))).thenReturn(saved);

        EntrepriseDTO added = controller.addEntreprise(new EntrepriseDTO(null, "Input", "Address"));
        EntrepriseDTO updated = controller.updateEntreprise(new EntrepriseDTO(8L, "Input", "Address"));

        assertEquals(8L, added.getId());
        assertEquals("Acme", added.getNom());
        assertEquals("Main Street", added.getAdresse());
        assertEquals(added.getId(), updated.getId());
        assertEquals(added.getNom(), updated.getNom());
        ArgumentCaptor<Entreprise> captor = ArgumentCaptor.forClass(Entreprise.class);
        verify(service).addEntreprise(captor.capture());
        assertEquals("Input", captor.getValue().getNom());
        verify(service).updateEntreprise(argThat(entity -> entity.getId().equals(8L)));
    }

    @Test
    void delegatesAllRemainingEntrepriseEndpointsAndHandlesMissingValues() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Acme");
        when(service.getEntrepriseById(1L)).thenReturn(entreprise);
        when(service.getEntrepriseById(2L)).thenReturn(null);
        when(service.getAllEntreprises()).thenReturn(List.of(entreprise));

        EntrepriseDTO found = controller.getEntrepriseById(1L);
        assertEquals(1L, found.getId());
        assertEquals("Acme", found.getNom());
        assertNull(found.getAdresse());
        assertNull(controller.getEntrepriseById(2L));
        List<EntrepriseDTO> results = controller.getAllEntreprises();
        assertEquals(1, results.size());
        assertEquals(1L, results.get(0).getId());
        assertEquals("Acme", results.get(0).getNom());
        controller.deleteEntreprise(1L);
        assertNull(controller.addEntreprise(null));
        assertNull(controller.updateEntreprise(null));

        verify(service).getEntrepriseById(1L);
        verify(service).getEntrepriseById(2L);
        verify(service).getAllEntreprises();
        verify(service).deleteEntreprise(1L);
        verify(service).addEntreprise(null);
        verify(service).updateEntreprise(null);
    }
}
