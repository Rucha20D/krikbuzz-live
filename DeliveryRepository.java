package com.krikbuzz.repository;
import com.krikbuzz.model.Delivery; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface DeliveryRepository extends JpaRepository<Delivery,Long>{List<Delivery> findByMatchIdAndSeqGreaterThanOrderBySeqAsc(String matchId,long seq); List<Delivery> findByMatchIdOrderBySeqAsc(String matchId); long countByMatchId(String matchId);}
