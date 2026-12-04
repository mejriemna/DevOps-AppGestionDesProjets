package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;
import tn.esprit.backend.service.impl.EquipeServiceImpl;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitaires des services : les repositories sont simulés avec Mockito,
 * aucune base de données n'est nécessaire.
 */
@ExtendWith(MockitoExtension.class)
class ServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    EquipeRepository equipeRepository;
    @Mock
    ProjetRepository projetRepository;
    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;
    @InjectMocks
    EquipeServiceImpl equipeService;
    @InjectMocks
    ProjetServiceImpl projetService;
    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    // ---------- Entreprise ----------

    @Test
    void entreprise_addAndUpdate() {
        Entreprise e = new Entreprise();
        when(entrepriseRepository.save(e)).thenReturn(e);

        assertSame(e, entrepriseService.addEntreprise(e));
        assertSame(e, entrepriseService.updateEntreprise(e));
        verify(entrepriseRepository, times(2)).save(e);
    }

    @Test
    void entreprise_delete() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void entreprise_getById_foundAndNotFound() {
        Entreprise e = new Entreprise();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.empty());

        assertSame(e, entrepriseService.getEntrepriseById(1L));
        assertNull(entrepriseService.getEntrepriseById(2L));
    }

    @Test
    void entreprise_getAll() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, entrepriseService.getAllEntreprises().size());
    }

    // ---------- Equipe ----------

    @Test
    void equipe_addAndUpdate() {
        Equipe eq = new Equipe();
        when(equipeRepository.save(eq)).thenReturn(eq);

        assertSame(eq, equipeService.addEquipe(eq));
        assertSame(eq, equipeService.updateEquipe(eq));
        verify(equipeRepository, times(2)).save(eq);
    }

    @Test
    void equipe_delete() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void equipe_getById_foundAndNotFound() {
        Equipe eq = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());

        assertSame(eq, equipeService.getEquipeById(1L));
        assertNull(equipeService.getEquipeById(2L));
    }

    @Test
    void equipe_getAllAndByEntreprise() {
        when(equipeRepository.findAll()).thenReturn(List.of(new Equipe()));
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(new Equipe(), new Equipe()));

        assertEquals(1, equipeService.getAllEquipes().size());
        assertEquals(2, equipeService.getEquipesByEntreprise(5L).size());
    }

    @Test
    void equipe_assignToEntreprise() {
        Equipe eq = new Equipe();
        Entreprise en = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(en));
        when(equipeRepository.save(eq)).thenReturn(eq);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(en, result.getEntreprise());
        verify(equipeRepository).save(eq);
    }

    @Test
    void equipe_assignToProjet() {
        Equipe eq = new Equipe();
        Projet p = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(eq)).thenReturn(eq);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertEquals(1, result.getProjets().size());
        verify(equipeRepository).save(eq);
    }

    // ---------- Projet ----------

    @Test
    void projet_addAndUpdate() {
        Projet p = new Projet();
        when(projetRepository.save(p)).thenReturn(p);

        assertSame(p, projetService.addProjet(p));
        assertSame(p, projetService.updateProjet(p));
        verify(projetRepository, times(2)).save(p);
    }

    @Test
    void projet_delete() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void projet_getById_foundAndNotFound() {
        Projet p = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        when(projetRepository.findById(2L)).thenReturn(Optional.empty());

        assertSame(p, projetService.getProjetById(1L));
        assertNull(projetService.getProjetById(2L));
    }

    @Test
    void projet_getAll() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet()));
        assertEquals(1, projetService.getAllProjets().size());
    }

    // ---------- ProjetDetaille ----------

    @Test
    void projetDetaille_addAndUpdate() {
        ProjetDetaille pd = new ProjetDetaille();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        assertSame(pd, projetDetailleService.addProjetDetaille(pd));
        assertSame(pd, projetDetailleService.updateProjetDetaille(pd));
        verify(projetDetailleRepository, times(2)).save(pd);
    }

    @Test
    void projetDetaille_delete() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void projetDetaille_getById_foundAndNotFound() {
        ProjetDetaille pd = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetDetailleRepository.findById(2L)).thenReturn(Optional.empty());

        assertSame(pd, projetDetailleService.getProjetDetailleById(1L));
        assertNull(projetDetailleService.getProjetDetailleById(2L));
    }

    @Test
    void projetDetaille_getAllAndByProjet() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(new ProjetDetaille()));
        when(projetDetailleRepository.findByProjetId(7L)).thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));

        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
        assertEquals(2, projetDetailleService.getProjetDetaillesByProjet(7L).size());
    }

    @Test
    void projetDetaille_assignToProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet p = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 3L);

        assertSame(p, result.getProjet());
        verify(projetDetailleRepository).save(pd);
    }
}
