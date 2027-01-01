package avarias_padaria.repositoty;

import avarias_padaria.entity.TipoPao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoPaoRepository extends JpaRepository<TipoPao, Long> {

    boolean existsByNomeIgnoreCase(String nome);
}
