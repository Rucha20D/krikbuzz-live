package com.krikbuzz.model;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="deliveries",uniqueConstraints=@UniqueConstraint(columnNames={"matchId","seq"}))
public class Delivery {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String matchId;
 @Column(nullable=false) public long seq;
 public int innings; public int overNumber; public int ballInOver; public int batterRuns; public int totalRuns; public int wickets;
 public boolean legal=true; public String commentary; public Instant createdAt=Instant.now();
 public Delivery() {}
}
