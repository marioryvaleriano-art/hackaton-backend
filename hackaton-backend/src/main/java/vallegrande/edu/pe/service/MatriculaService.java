package vallegrande.edu.pe.service;

import org.springframework.web.multipart.MultipartFile;
import vallegrande.edu.pe.model.Matricula;

import java.util.List;

public interface MatriculaService {

    List<Matricula> listarTodos();

    List<Matricula> listarPorEstado(String estado);

    Matricula buscarPorId(Integer id);

    Matricula guardar(Matricula matricula);

    Matricula actualizar(Integer id, Matricula matricula);

    Matricula eliminar(Integer id);

    Matricula restaurar(Integer id);

    void eliminarFisico(Integer id);

    byte[] exportarExcel(String estado);

    byte[] exportarPdf(String estado);
}