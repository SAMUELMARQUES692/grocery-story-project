package dev.samuel.projectgrocery.entity;

import dev.samuel.projectgrocery.exception.EstoqueDisponivelInsuficienteException;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "estoque_deposito")
@ToString(exclude = {"produto"})
@EqualsAndHashCode(of = "id")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EstoqueDeposito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false, unique = true)
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;

    @Version
    private Long version;

    @Column(name = "estoque_minimo", nullable = false)
    private Integer estoqueMinimo;

    @Column(length = 100, nullable = false)
    private String localizacao;

    @Builder.Default
    @Column(name = "quantidade_reservada", nullable = false)
    private Integer quantidadeReservada = 0;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Integer getDisponivel() {
        return quantidade - quantidadeReservada;
    }

    public void reservar(int quantidadeAReservar) {
        int disponivel = getDisponivel();

        if (quantidadeAReservar > disponivel) {
            throw new EstoqueDisponivelInsuficienteException(produto.getNome(), quantidadeAReservar, disponivel);
        }

        int novaReservar = quantidadeAReservar + quantidadeReservada;
        setQuantidadeReservada(novaReservar);
    }

    public void liberarReserva(int quantidadeALiberar) {

        if (quantidadeALiberar > quantidadeReservada) {
            throw new IllegalStateException("Tentativa de liberar " + quantidadeALiberar + " mas só há " + quantidadeReservada + " reservadas");
        }

        int liberar = quantidadeReservada - quantidadeALiberar;
        setQuantidadeReservada(liberar);
    }
}
