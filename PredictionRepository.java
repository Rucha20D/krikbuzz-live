package com.krikbuzz.repository;
import com.krikbuzz.model.Prediction; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface PredictionRepository extends JpaRepository<Prediction,Long>{boolean existsByUserIdAndMatchIdAndInningsAndOverNumber(Long u,String m,int i,int o); List<Prediction> findByMatchIdOrderByPointsDesc(String m); List<Prediction> findByMatchId(String m);}
