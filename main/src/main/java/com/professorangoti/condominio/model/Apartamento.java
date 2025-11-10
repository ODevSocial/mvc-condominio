package com.professorangoti.condominio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "apartamento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Apartamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_apartamento")
    private Long id;

    @NotNull(message = "O número da porta é obrigatório")
    @Min(value = 1, message = "O número da porta deve ser maior que zero")
    @Column(name = "numero_porta", nullable = false)
    private Integer numeroPorta;

    @NotNull(message = "A quantidade de quartos é obrigatória")
    @Min(value = 1, message = "Deve haver pelo menos 1 quarto")
    @Max(value = 10, message = "Máximo de 10 quartos permitido")
    @Column(name = "quantidade_quartos", nullable = false)
    private Integer quantidadeQuartos;

    @NotBlank(message = "O tipo de ocupação é obrigatório")
    @Pattern(
        regexp = "Proprietário|Inquilino|Vazio",
        message = "Tipo de ocupação deve ser: Proprietário, Inquilino ou Vazio"
    )
    @Column(name = "tipo_ocupacao", nullable = false, length = 20)
    private String tipoOcupacao;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(
        name = "proprietario_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_apartamento_proprietario")
    )
    @NotNull(message = "O proprietário é obrigatório")
    private Proprietario proprietario;

    public Apartamento(Integer numeroPorta, Integer quantidadeQuartos,
                      String tipoOcupacao, Proprietario proprietario) {
        this.numeroPorta = numeroPorta;
        this.quantidadeQuartos = quantidadeQuartos;
        this.tipoOcupacao = tipoOcupacao;
        this.proprietario = proprietario;
    }
}