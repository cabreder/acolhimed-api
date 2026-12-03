package br.cefet.acolhimed.repository;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import br.cefet.acolhimed.entity.MensagemChat;

public interface MensagemChatRepository extends JpaRepository<MensagemChat, Long> {
    List<MensagemChat> findByConsultaIdOrderByIdDesc(String consultaId, Pageable pageable);
    List<MensagemChat> findByConsultaIdAndIdLessThanOrderByIdDesc(String consultaId, Long antes, Pageable pageable);
    List<MensagemChat> findByConsultaIdAndIdGreaterThanOrderByIdAsc(String consultaId, Long depois, Pageable pageable);
}
