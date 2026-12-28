package avarias_padaria.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

/**
 * Registro de uma avaria: quantidade de um tipo de pao perida em um dia,
 * com motivo opcional
 */

@Entity
@Table(name = "avaria")
public class Avaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Selecione o tipo de pao")
    @ManyToOne(optional = false)
    @JoinColumn(name = "tipo_pao_id", nullable = false)
    private TipoPao tipoPao;

    @NotNull(message = "Informe a quantidade")
    @Min(value = 1, message = "A quantidade deve ser maior que zero")
    @Column(nullable = false)
    private Integer quantidade;

    @NotNull(message = "Informe a data")
    @PastOrPresent(message = "A data nao pode ser futura")
    @Column(nullable = false)
    private LocalDate data;

    @Column(length = 200)
    private String motivo;

    public Avaria() {
    }

    public Avaria(TipoPao tipoPao, Integer quantidade, LocalDate data, String motivo) {
        this.tipoPao = tipoPao;
        this.quantidade = quantidade;
        this.data = data;
        this.motivo = motivo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoPao getTipoPao() {
        return tipoPao;
    }

    public void setTipoPao(TipoPao tipoPao) {
        this.tipoPao = tipoPao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}
