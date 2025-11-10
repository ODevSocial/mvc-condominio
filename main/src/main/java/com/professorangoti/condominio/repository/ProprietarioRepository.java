package com.professorangoti.condominio.repository;

import com.professorangoti.condominio.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProprietarioRepository extends JpaRepository<Proprietario, Long> {

    List<Proprietario> findByNomeContainingIgnoreCase(String nome);
    Optional<Proprietario> findByTelefone(String telefone);
    List<Proprietario> findAllByOrderByNomeAsc();
    boolean existsByTelefone(String telefone);

    @Query("SELECT p FROM Proprietario p WHERE SIZE(p.apartamentos) > :minApartamentos")
    List<Proprietario> findProprietariosComMaisDeNApartamentos(@Param("minApartamentos") int minApartamentos);

    @Query("SELECT DISTINCT p FROM Proprietario p JOIN FETCH p.apartamentos a WHERE a.tipoOcupacao = 'Vazio'")
    List<Proprietario> findProprietariosComApartamentosVazios();
}