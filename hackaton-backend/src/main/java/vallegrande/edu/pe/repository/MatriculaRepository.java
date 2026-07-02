package vallegrande.edu.pe.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vallegrande.edu.pe.model.Matricula;

import java.util.List;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Integer> {

    @Query("SELECT m FROM Matricula m WHERE m.fechaEliminacion IS NULL")
    List<Matricula> listarActivos();

    @Query("SELECT m FROM Matricula m WHERE m.fechaEliminacion IS NOT NULL")
    List<Matricula> listarInactivos();
}