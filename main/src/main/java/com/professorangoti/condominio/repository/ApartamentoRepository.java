package com.professorangoti.condominio.repository;

import com.professorangoti.condominio.model.Apartamento;
import com.professorangoti.condominio.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApartamentoRepository extends JpaRepository<Apartamento, Long> {

    Optional<Apartamento> findByNumeroPorta(Integer numeroPorta);
    List<Apartamento> findByTipoOcupacao(String tipoOcupacao);
    List<Apartamento> findByProprietario(Proprietario proprietario);
    List<Apartamento> findByProprietarioId(Long proprietarioId);
    List<Apartamento> findAllByOrderByNumeroPortaAsc();
    boolean existsByNumeroPorta(Integer numeroPorta);
    long countByTipoOcupacao(String tipoOcupacao);

    @Query("SELECT a FROM Apartamento a JOIN FETCH a.proprietario")
    List<Apartamento> findAllWithProprietarios();

    @Query("""
           SELECT a FROM Apartamento a WHERE \
           (:tipoOcupacao IS NULL OR a.tipoOcupacao = :tipoOcupacao) AND \
           a.quantidadeQuartos >= :minQuartos\
           """)
    List<Apartamento> findByFiltros(
        @Param("tipoOcupacao") String tipoOcupacao,
        @Param("minQuartos") Integer minQuartos
    );
}