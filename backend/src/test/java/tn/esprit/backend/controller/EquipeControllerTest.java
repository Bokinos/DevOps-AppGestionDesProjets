package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService service;
    @InjectMocks
    private EquipeController controller;

    @Test
    void delegatesEquipeCrudAndQueryEndpoints() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        when(service.addEquipe(any(EquipeDTO.class))).thenReturn(equipe);
        when(service.updateEquipe(any(EquipeDTO.class))).thenReturn(equipe);
        when(service.getEquipeById(1L)).thenReturn(equipe);
        when(service.getAllEquipes()).thenReturn(List.of(equipe));
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(equipe));
        EquipeDTO dto = new EquipeDTO(1L, "Alpha", "Dev", 2L);

        assertSame(equipe, controller.addEquipe(dto));
        assertSame(equipe, controller.updateEquipe(dto));
        assertSame(equipe, controller.getEquipeById(1L));
        assertEquals(List.of(equipe), controller.getAllEquipes());
        assertEquals(List.of(equipe), controller.getEquipesByEntreprise(2L));
        controller.deleteEquipe(1L);

        verify(service).addEquipe(dto);
        verify(service).updateEquipe(dto);
        verify(service).getEquipeById(1L);
        verify(service).getAllEquipes();
        verify(service).getEquipesByEntreprise(2L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void delegatesEquipeAssignmentEndpoints() {
        Equipe equipe = new Equipe();
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(equipe);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(equipe);

        assertSame(equipe, controller.assignEquipeToEntreprise(1L, 2L));
        assertSame(equipe, controller.assignEquipeToProjet(1L, 3L));

        verify(service).assignEquipeToEntreprise(1L, 2L);
        verify(service).assignEquipeToProjet(1L, 3L);
    }
}
