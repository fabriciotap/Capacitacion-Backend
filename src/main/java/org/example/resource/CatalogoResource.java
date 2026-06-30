package org.example.resource;

import org.example.dto.CatalogoDto;
import org.example.dto.commons.SolicitudWs;
import org.example.service.CatalogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/catalogo")
public class CatalogoResource {

    @Autowired
    private CatalogoService catalogoService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaCatalogos() {
        try {
            return new ResponseEntity<>(catalogoService.consultaCatalogos(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/estado")
    public ResponseEntity<?> consultaEstado(@RequestBody SolicitudWs solicitudWs) {
        try {
            return new ResponseEntity<>(catalogoService.consultarCatalogosPorEstado(solicitudWs.getEstado()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/ver/{id}")
    public ResponseEntity<?> ver(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(catalogoService.obtenerPorId(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody CatalogoDto catalogoDto) {
        try {
            return new ResponseEntity<>(catalogoService.guardar(catalogoDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminarFisico(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(catalogoService.eliminarFisico(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/eliminar-logico/{id}")
    public ResponseEntity<?> eliminarLogico(@PathVariable Long id, @RequestParam(required = false, defaultValue = "SYSTEM") String usuario) {
        try {
            return new ResponseEntity<>(catalogoService.eliminarLogico(id, usuario), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
