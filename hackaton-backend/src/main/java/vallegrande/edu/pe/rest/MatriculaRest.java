package vallegrande.edu.pe.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import vallegrande.edu.pe.model.Matricula;
import vallegrande.edu.pe.service.MatriculaService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/matricula")
@CrossOrigin(origins = "*")
@Tag(name = "Matrícula API", description = "CRUD completo de matrículas")
public class MatriculaRest {

    @Autowired
    private MatriculaService service;

    @GetMapping
    public List<Matricula> listar() {
        return service.listarTodos();
    }

    @GetMapping("/estado")
    public List<Matricula> porEstado(@RequestParam String estado) {
        return service.listarPorEstado(estado);
    }

    @GetMapping("/{id}")
    public Matricula porId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Matricula crear(@RequestBody Matricula matricula) {
        return service.guardar(matricula);
    }

    @PutMapping("/{id}")
    public Matricula actualizar(@PathVariable Integer id, @RequestBody Matricula matricula) {
        return service.actualizar(id, matricula);
    }

    @PatchMapping("/{id}/eliminar")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.ok("Matrícula desactivada.");
    }

    @PatchMapping("/{id}/restaurar")
    public ResponseEntity<String> restaurar(@PathVariable Integer id) {
        service.restaurar(id);
        return ResponseEntity.ok("Matrícula restaurada.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarFisico(@PathVariable Integer id) {
        service.eliminarFisico(id);
        return ResponseEntity.ok("Matrícula eliminada permanentemente.");
    }

    @GetMapping("/excel")
    @Operation(summary = "Exportar matrículas a Excel", description = "Descarga un archivo CSV con las matrículas filtradas por estado")
    public ResponseEntity<byte[]> exportarExcel(@RequestParam(required = false) String estado) {

        byte[] bytes = service.exportarExcel(estado);

        String fecha = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmm"));
        String nombre = "matriculas_" + fecha + ".csv";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombre)
                .contentType(MediaType.TEXT_PLAIN)
                .body(bytes);
    }

    @GetMapping("/pdf")
    @Operation(summary = "Exportar matrículas a PDF", description = "Descarga un archivo PDF con las matrículas filtradas por estado")
    public ResponseEntity<byte[]> exportarPdf(@RequestParam(required = false) String estado) {

        byte[] bytes = service.exportarPdf(estado);

        String fecha = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmm"));
        String nombre = "matriculas_" + fecha + ".txt";

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombre)
                .contentType(MediaType.TEXT_PLAIN)
                .body(bytes);
    }
}
