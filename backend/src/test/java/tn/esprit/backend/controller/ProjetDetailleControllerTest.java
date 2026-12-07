package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService service;
    @InjectMocks
    private ProjetDetailleController controller;

    @Test
    void delegatesAllDetailleEndpoints() {
        ProjetDetaille detaille = new ProjetDetaille();
        detaille.setId(1L);
        ProjetDetailleDTO dto = new ProjetDetailleDTO(1L, "Description", "Java", 10.0, null, 2L);
        when(service.addProjetDetaille(dto)).thenReturn(detaille);
        when(service.updateProjetDetaille(dto)).thenReturn(detaille);
        when(service.getProjetDetailleById(1L)).thenReturn(detaille);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(detaille));
        when(service.getProjetDetaillesByProjet(2L)).thenReturn(List.of(detaille));
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(detaille);

        assertSame(detaille, controller.addProjetDetaille(dto));
        assertSame(detaille, controller.updateProjetDetaille(dto));
        assertSame(detaille, controller.getProjetDetailleById(1L));
        assertEquals(List.of(detaille), controller.getAllProjetsDetailles());
        assertEquals(List.of(detaille), controller.getProjetDetaillesByProjet(2L));
        assertSame(detaille, controller.assignProjetDetailleToProjet(1L, 2L));
        controller.deleteProjetDetaille(1L);

        verify(service).addProjetDetaille(dto);
        verify(service).updateProjetDetaille(dto);
        verify(service).getProjetDetailleById(1L);
        verify(service).getAllProjetsDetailles();
        verify(service).getProjetDetaillesByProjet(2L);
        verify(service).assignProjetDetailleToProjet(1L, 2L);
        verify(service).deleteProjetDetaille(1L);
    }
}
