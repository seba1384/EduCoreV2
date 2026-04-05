package com.duoc.EduCoreV2.controller;

import com.duoc.EduCoreV2.model.Curso;
import com.duoc.EduCoreV2.service.CursoService;
import jakarta.validation.Valid;
import org.apache.juli.logging.Log;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/educore2")
public class CursoController {
    // Variable para el servicio
    private final CursoService cursoService;

    // Contructor
    public CursoController(CursoService cursoService){
        this.cursoService = cursoService;
    }

    // Get = Obtener Listar
    @GetMapping
    public ResponseEntity<?> obtenerCursos(){
        try {
            List<Curso> cursos = cursoService.obtenerCursos();
            return ResponseEntity.ok(cursos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al listar productos");
        }
    }

    // Get: Buscar Por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id){
        try {
            Curso curso = cursoService.obtenerPorId(id);

            if (curso == null){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No encontrado 404");
            }
            return ResponseEntity.ok(curso);
        } catch (Exception e ){
            return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al buscar");
        }
    }

    // POST Guardar Ingresar
    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Curso curso){
        try {
            if (curso.getRut() == null || curso.getEstudiante() == null || curso.getCurso() == null || curso.getEstado() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Todos lo campos son obligatorios");
            }



            Curso nuevoCurso = cursoService.guardar(curso);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCurso);

        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al guardar");
        }
    }

    // DELETE Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCurso(@PathVariable Long id){
        try {
            if (!cursoService.existePorId(id)){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Producto no encontrado");
            }

            cursoService.eliminarCurso(id);

            return ResponseEntity.ok("Producto eliminado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al eliminar");
        }
    }

    // ACTUALIZAR TODOS
    @PutMapping("/{id}")
    public ResponseEntity<Curso>actualizarCompleta(@PathVariable Long id, @RequestBody Curso curso){
        return cursoService.actualizarCompleta(id, curso).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //ACTUALIZAR ESPECIFICO
    @PatchMapping("/{id}")
    public ResponseEntity<Curso> actualizarParcial(@PathVariable Long id, @RequestBody Curso curso){
        return cursoService.actaulizarParcial(id, curso).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
