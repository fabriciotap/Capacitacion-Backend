package org.example.resource;

import org.example.dto.CatalogoNivelDto;
import org.example.service.CatalogoNivelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cuenta_contable")
public class CatalogoNivelResource {

    @Autowired
    private CatalogoNivelService catalogoNivelService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaCatalogoNiveles() {
        try {
            return new ResponseEntity<>(catalogoNivelService.consultaCatalogoNiveles(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody CatalogoNivelDto catalogoNivelDto) {
        try {
            return new ResponseEntity<>(catalogoNivelService.guardar(catalogoNivelDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/editar")
    public ResponseEntity<?> editar(@RequestBody CatalogoNivelDto catalogoNivelDto) {
        try {
            return new ResponseEntity<>(catalogoNivelService.editar(catalogoNivelDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(catalogoNivelService.eliminar(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
