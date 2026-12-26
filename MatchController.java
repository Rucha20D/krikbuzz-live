package com.krikbuzz.controller;
import com.krikbuzz.model.*;import com.krikbuzz.repository.*;import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import java.util.*;
@RestController @RequestMapping("/api/matches") public class MatchController {
 private final MatchRepository matches;private final DeliveryRepository balls;
 public MatchController(MatchRepository m,DeliveryRepository b){matches=m;balls=b;}
 @GetMapping public List<CricketMatch> all(){return matches.findAll();}
 @GetMapping("/{id}") public ResponseEntity<?> one(@PathVariable String id){return matches.findById(id).<ResponseEntity<?>>map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @GetMapping("/{id}/balls") public ResponseEntity<?> feed(@PathVariable String id,@RequestParam(defaultValue="0") long since){if(!matches.existsById(id))return ResponseEntity.notFound().build();return ResponseEntity.ok(Map.of("balls",balls.findByMatchIdAndSeqGreaterThanOrderBySeqAsc(id,since)));}
 @GetMapping("/{id}/scorecard") public ResponseEntity<?> score(@PathVariable String id){return matches.findById(id).<ResponseEntity<?>>map(m->ResponseEntity.ok(Map.of("match",m,"balls",balls.findByMatchIdOrderBySeqAsc(id)))).orElse(ResponseEntity.notFound().build());}
}
