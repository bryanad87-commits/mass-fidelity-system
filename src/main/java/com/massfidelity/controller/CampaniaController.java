package com.massfidelity.controller;

import com.massfidelity.service.CampaniaService;
import com.massfidelity.model.Campania;
import java.util.List;

public class CampaniaController {
    private CampaniaService campaniaService;
    
    public CampaniaController() {
        this.campaniaService = new CampaniaService();
    }
    
    public boolean crearCampania(Campania campania) {
        return campaniaService.crearCampania(campania);
    }
    
    public List<Campania> obtenerTodasLasCampanias() {
        return campaniaService.obtenerTodasLasCampanias();
    }
    
    public boolean activarCampania(int campaniaId) {
        return campaniaService.activarCampania(campaniaId);
    }
    
    public boolean desactivarCampania(int campaniaId) {
        return campaniaService.desactivarCampania(campaniaId);
    }
    
    public boolean eliminarCampania(int campaniaId) {
        return campaniaService.eliminarCampania(campaniaId);
    }
}