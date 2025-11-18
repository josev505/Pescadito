package com.example.pescadito;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascota")
public class CombinadoController {
    private final CombinadoService combinadoService;

    public CombinadoController (CombinadoService combinadoService){
        this.combinadoService = combinadoService;
    }

    @GetMapping
    public List<Combinado> obtenerCombinado(){
        return combinadoService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Combinado>
    obtenerCombinadoPorId(@PathVariable Integer id){
        return combinadoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?>
    crearCombinado(@RequestBody Combinado combinado){
        if(combinado.getNombre() == null || combinado.getNombre().trim().isEmpty()){
            return ResponseEntity.badRequest().body("El campo nombre es obligatorio");
        }
        if(combinado.getDescripcion() == null ){
            return ResponseEntity.badRequest().body("El campo Descripcion es obligatorio");
        }

        if(Combinado.getCategoria() == null || combinado.getCategoria().trim().isEmpty()){
            return ResponseEntity.badRequest().body("El campo Categoria es obligatorio");
        }

        if (combinado.getPrecio() == null){
            return ResponseEntity.badRequest().body("El campo Precio es obligatorio");
        }
        return ResponseEntity.ok(combinadoService.crearCombinado(combinado));

    }

}












































