package avarias_padaria.repositoty;

import avarias_padaria.entity.Avaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface AvariaRepository extends JpaRepository<Avaria,Long> {

    List<Avaria> findAllByOrderByDataDesc();

    /**
     * Agrupar as avarias por tipo de pão e por dta, somando a quantidade.
     * Cada linha do resultado e: [nomeDopao, data, totlaQuantidade]
     */
    @Query("""
            select a.tipoPao.nome, a.data, sum(a.quantidade)
            from Avaria a
            group by a.tipoPao.nome, a.data
            order by a.data desc, a.tipoPao.nome asc
            """)
    List<Object[]> buscaReumoPorPaoEDta();

    /**
     * Soma total de avarias por tipo de pao (todas as datas).
     * Cada linha: [NomeDoPao, totalQuantidade].
     */
    @Query("""
            select a.tipoPao.nome, sum(a.quantidade)
            from Avaria a 
            group by a.tipoPao.nome         
            order by sum(a.quantidade) desc 
            """)
    List<Object[]> biscarTotalPorPai();

    List<Avaria> finByDataBetweenOrderByDataDesc(LocalDate Inicio, LocalDate Fim);
}
