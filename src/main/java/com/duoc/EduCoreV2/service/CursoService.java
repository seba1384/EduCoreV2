package com.duoc.EduCoreV2.service;

import com.duoc.EduCoreV2.model.Curso;
import com.duoc.EduCoreV2.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {
    // Variable del repositorio
    public final CursoRepository cursoRepository;

    // ontructor para inyectar el repocitorio
    public CursoService(CursoRepository cursoRepository){
        this.cursoRepository= cursoRepository;
    }

    // OBTENER TODOS LOS CURSOS
    public List<Curso> obtenerCursos(){
        return cursoRepository.findAll();
    }

    // BUSCAR POR ID
    public Curso obtenerPorId(Long id) {
        Optional<Curso> curso = cursoRepository.findById(id);

        //7  Si existe, lo devuelve; si no, devuelve null
        return curso.orElse(null);
    }

    // GUARDAR
    public Curso guardar(Curso curso){
        return cursoRepository.save(curso);
    }

    // ELIMINAR
    public void eliminarCurso(Long id) {
        cursoRepository.deleteById(id);
    }

    // Vereficar si existe por Id
    public boolean existePorId(Long id){
        return cursoRepository.existsById(id);
    }

    // ACTUALIZAR TODOS
    public Optional<Curso> actualizarCompleta(Long id, Curso cursoActualizado){
        return cursoRepository.findById(id).map(curso -> {
            curso.setRut(cursoActualizado.getRut());
            curso.setEstudiante(cursoActualizado.getEstudiante());
            curso.setCurso(cursoActualizado.getCurso());
            curso.setCurso(cursoActualizado.getCurso());
            curso.setEstado(cursoActualizado.getEstado());
            return cursoRepository.save(curso);
        });
    }

    // ACTUALIZAR DATO ESPECIFICO - PATCH
    public Optional<Curso> actaulizarParcial(Long id, Curso cursoParcial){
        return cursoRepository.findById(id).map(curso -> {
            if (cursoParcial.getRut() != null){
                curso.setRut(cursoParcial.getRut());
            }

            if (cursoParcial.getEstudiante() != null){
                curso.setEstudiante(cursoParcial.getEstudiante());
            }


            if (cursoParcial.getCurso() != null){
                curso.setCurso(cursoParcial.getCurso());
            }


            if (cursoParcial.getEstado() != null){
                curso.setEstado(cursoParcial.getEstado());
            }

            return cursoRepository.save(curso);
        });
    }
}
