package avarias_padaria.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

/**
 * Representa um tipo de pao vendido pela padaria
 * (ex.: pao frances, pao de forma, binsaquinha).
 */

@Entity
@Table(name = "tipo_pao")
public class TipoPao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do pao e obrigatorio")
    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    /** Preco de venda, usado apenas para refencia (opcional). */
    @Column(precision = 10, scale = 2)
    private BigDecimal precoVenda;

    public TipoPao() {

    }

    public TipoPao(String nome, BigDecimal precoVenda) {
        this.nome = nome;
        this.precoVenda = precoVenda;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }
}
