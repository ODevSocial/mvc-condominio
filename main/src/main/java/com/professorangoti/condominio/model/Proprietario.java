package com.professorangoti.condominio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "proprietario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proprietario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proprietario")
    private Long id;

    @NotBlank(message = "O nome do proprietário é obrigatório")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "O telefone é obrigatório")
    @Pattern(
        regexp = "\\(\\d{2}\\)\\s?\\d{4,5}-\\d{4}",
        message = "Telefone deve estar no formato (XX) XXXXX-XXXX"
    )
    @Column(nullable = false, length = 20)
    private String telefone;

    @OneToMany(
        mappedBy = "proprietario",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private List<Apartamento> apartamentos = new ArrayList<>();

    public void adicionarApartamento(Apartamento apartamento) {
        apartamentos.add(apartamento);
        apartamento.setProprietario(this);
    }

    public void removerApartamento(Apartamento apartamento) {
        apartamentos.remove(apartamento);
        apartamento.setProprietario(null);
    }
}