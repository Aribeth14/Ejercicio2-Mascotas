package com.example.mascotas.controller;
import com.example.mascotas.model.Mascota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/mascotas")

public class MascotaController {
    private List<Mascota> mascotas = new ArrayList<>();
    public MascotaController(){
        mascotas.add(new Mascota(1L,"Tino","Perro",LocalDate.of(2022,1,10),"Alessia"));
        mascotas.add(new Mascota(2L,"Oliva","Gata",LocalDate.of(2019,5,20),"Ariana"));
        mascotas.add(new Mascota(3L,"Zeus","Perro",LocalDate.of(2021,11,1),"Jordan"));
    }
    // GET /mascotas
    @GetMapping
    public ResponseEntity<List<Mascota>> obtenerTodos(){
        return ResponseEntity.ok(mascotas);
    }
    // GET /mascotas/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Mascota>obtenerporId(@PathVariable Long id){
        for(Mascota m:mascotas){
            if(m.getId().equals(id)){
                return ResponseEntity.ok(m);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    // GET /mascotas/menores?edad=...
    @GetMapping("/menores")
    public ResponseEntity<List<Mascota>>obtenerMenores(@RequestParam int edad){
        List<Mascota> resultado = new ArrayList<>();
        for(Mascota m:mascotas){
            int edadMascota=Period.between(m.getFechaNacimiento(),LocalDate.now()).getYears();
            if(edadMascota < edad ){
                resultado.add(m);
            }
        }
        return ResponseEntity.ok(resultado);
    }
    // POST /mascotas
    @PostMapping
    public ResponseEntity<Mascota> crearMascotas(@RequestBody Mascota mascota){
        mascotas.add(mascota);
        return  ResponseEntity.status(HttpStatus.CREATED).body(mascota);
    }

}
