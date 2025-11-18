package com.example.pescadito;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CombinadoService {
    private CombinadoRepository combinadoRepository;

    public void CombinadoRepository(CombinadoRepository combinadoRepository){
        this.combinadoRepository = combinadoRepository;
    }

    // 1. Listar todos los combinados
    public List<Combinado> listarTodas(){
        return combinadoRepository.findAll();
    }

    // 2. Buscar por id
    public Optional<Combinado> buscarPorId(Integer id){
        return combinadoRepository.findById(id);
    }

    // 3.Crear combinado
    public Combinado crearCombinado(Combinado combinado){
        return combinadoRepository.save(combinado);
    }

    // 4. Buscar por Disponibiliadad
    public Combinado BuscarDisponibilidad(boolean disponible, Combinado combinado){
        combinado.setId(disponible);
        return combinadoRepository.save(combinado);
    }

    // 5. Eliminamos combinado
    public void eliminarCombinado(Integer id){
        combinadoRepository.deleteById(id);
    }

}












































