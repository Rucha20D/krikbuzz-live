package com.krikbuzz.repository;
import com.krikbuzz.model.CricketMatch; import org.springframework.data.jpa.repository.JpaRepository;
public interface MatchRepository extends JpaRepository<CricketMatch,String>{}
