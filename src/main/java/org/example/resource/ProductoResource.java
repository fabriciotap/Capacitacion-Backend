package org.example.resource;

import org.example.dto.ProductoDto;
import org.example.dto.commons.SolicitudWs;
import org.example.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producto")
public class ProductoResource {

    @Autowired
    private ProductoService productoService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaProductos() {
        try {
            return new ResponseEntity<>(productoService.consultaProductos(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/estado")
    public ResponseEntity<?> consultaEstado(@RequestBody SolicitudWs solicitudWs) {
        try {
            return new ResponseEntity<>(productoService.consultarProductosPorEstado(solicitudWs.getEstado()), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/ver/{id}")
    public ResponseEntity<?> ver(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(productoService.obtenerPorId(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody ProductoDto productoDto) {
        try {
            return new ResponseEntity<>(productoService.guardar(productoDto), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(productoService.eliminar(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
