package vallegrande.edu.pe.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vallegrande.edu.pe.model.Matricula;
import vallegrande.edu.pe.repository.MatriculaRepository;
import vallegrande.edu.pe.service.MatriculaService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MatriculaServiceImpl implements MatriculaService {

    @Autowired
    private MatriculaRepository repository;

    @Override
    public List<Matricula> listarTodos() {
        return repository.findAll();
    }

    @Override
    public List<Matricula> listarPorEstado(String estado) {
        if ("Inactivo".equalsIgnoreCase(estado) || "I".equalsIgnoreCase(estado)) {
            return repository.listarInactivos();
        }
        return repository.listarActivos();
    }

    @Override
    public Matricula buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Matricula guardar(Matricula matricula) {
        if (matricula.getFechaCreacion() == null) {
            matricula.setFechaCreacion(LocalDateTime.now());
        }
        return repository.save(matricula);
    }

    @Override
    public Matricula actualizar(Integer id, Matricula matricula) {
        return repository.findById(id).map(m -> {
            m.setIdMatricula(matricula.getIdMatricula());
            m.setEstudiante(matricula.getEstudiante());
            m.setNombreCarrera(matricula.getNombreCarrera());
            m.setNombreSede(matricula.getNombreSede());
            m.setPromotor(matricula.getPromotor());
            m.setMonto(matricula.getMonto());
            m.setFechaActualizacion(LocalDateTime.now());
            return repository.save(m);
        }).orElse(null);
    }

    @Override
    public Matricula eliminar(Integer id) {
        return repository.findById(id).map(m -> {
            m.setFechaEliminacion(LocalDateTime.now());
            return repository.save(m);
        }).orElse(null);
    }

    @Override
    public Matricula restaurar(Integer id) {
        return repository.findById(id).map(m -> {
            m.setFechaRestauracion(LocalDateTime.now());
            m.setFechaEliminacion(null);
            return repository.save(m);
        }).orElse(null);
    }

    @Override
    public void eliminarFisico(Integer id) {
        repository.deleteById(id);
    }

    // =========================
    // 📊 EXCEL (CSV SIMPLE)
    // =========================
    @Override
    public byte[] exportarExcel(String estado) {
        try {
            List<Matricula> lista = listarPorEstado(estado);

            StringBuilder sb = new StringBuilder();
            sb.append("ID Matricula,Estudiante,Nombre de la Carrera,Nombre de la Sede,Promotor,Monto (S/),Estado\n");

            for (Matricula m : lista) {
                sb.append(escaparCSV(m.getIdMatricula())).append(",");
                sb.append(escaparCSV(m.getEstudiante())).append(",");
                sb.append(escaparCSV(m.getNombreCarrera())).append(",");
                sb.append(escaparCSV(m.getNombreSede())).append(",");
                sb.append(escaparCSV(m.getPromotor())).append(",");
                sb.append(String.format("%.2f", m.getMonto())).append(",");
                sb.append(escaparCSV(m.getEstado())).append("\n");
            }

            return sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Error al exportar Excel: " + e.getMessage(), e);
        }
    }

    // =========================
    // 📄 PDF (TEXTO PLANO)
    // =========================
    @Override
    public byte[] exportarPdf(String estado) {
        try {
            List<Matricula> lista = listarPorEstado(estado);

            StringBuilder sb = new StringBuilder();
            sb.append("===================================================\n");
            sb.append("        REPORTE DE MATRICULAS\n");
            sb.append("===================================================\n\n");

            if (estado != null && !estado.isEmpty()) {
                sb.append("Estado: ").append(estado).append("\n");
            }
            sb.append("Fecha: ").append(java.time.LocalDateTime.now()).append("\n");
            sb.append("Total: ").append(lista.size()).append(" registros\n");
            sb.append("\n===================================================\n\n");

            for (Matricula m : lista) {
                sb.append("ID: ").append(m.getIdMatricula()).append("\n");
                sb.append("Estudiante: ").append(m.getEstudiante()).append("\n");
                sb.append("Carrera: ").append(m.getNombreCarrera()).append("\n");
                sb.append("Sede: ").append(m.getNombreSede()).append("\n");
                sb.append("Promotor: ").append(m.getPromotor()).append("\n");
                sb.append("Monto: S/ ").append(String.format("%.2f", m.getMonto())).append("\n");
                sb.append("Estado: ").append(m.getEstado()).append("\n");
                sb.append("---------------------------------------------------\n");
            }

            sb.append("\n===================================================\n");
            sb.append("FIN DEL REPORTE\n");
            sb.append("===================================================\n");

            return sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Error al exportar PDF: " + e.getMessage(), e);
        }
    }

    // Método auxiliar para escapar valores en CSV
    private String escaparCSV(String valor) {
        if (valor == null) return "";
        if (valor.contains(",") || valor.contains("\"") || valor.contains("\n")) {
            return "\"" + valor.replace("\"", "\"\"") + "\"";
        }
        return valor;
    }
}
