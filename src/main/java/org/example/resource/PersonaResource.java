package org.example.resource;

import org.example.dto.PersonaDto;
import org.example.dto.commons.SolicitudWs;
import org.example.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/persona")
public class PersonaResource {
    @Autowired
    private PersonaService personaService;

    @PostMapping("/list")
    public ResponseEntity<?> consultaPersonas(){
        try{
            return new ResponseEntity<>(personaService.consultaPersonas(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/estado{")
    public ResponseEntity<?> consultaEstado(@RequestBody SolicitudWs solocitudWs){
        try {
            return new ResponseEntity<>(personaService.consultarPersonasPorEstado(solocitudWs.getEstado()), HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity <? > guardar(@RequestBody PersonaDto personaDto){
        try {
            return new ResponseEntity<>(personaService.guardar(personaDto), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}