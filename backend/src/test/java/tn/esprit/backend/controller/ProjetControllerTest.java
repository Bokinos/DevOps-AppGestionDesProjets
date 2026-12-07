package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService service;
    @InjectMocks
    private ProjetController controller;

    @Test
    void delegatesAllProjetEndpoints() {
        Projet projet = new Projet();
        projet.setId(1L);
        ProjetDTO dto = new ProjetDTO(1L, "Migration");
        when(service.addProjet(dto)).thenReturn(projet);
        when(service.updateProjet(dto)).thenReturn(projet);
        when(service.getProjetById(1L)).thenReturn(projet);
        when(service.getAllProjets()).thenReturn(List.of(projet));

        assertSame(projet, controller.addProjet(dto));
        assertSame(projet, controller.updateProjet(dto));
        assertSame(projet, controller.getProjetById(1L));
        assertEquals(List.of(projet), controller.getAllProjets());
        controller.deleteProjet(1L);

        verify(service).addProjet(dto);
        verify(service).updateProjet(dto);
        verify(service).getProjetById(1L);
        verify(service).getAllProjets();
        verify(service).deleteProjet(1L);
    }
}
