package com.krikbuzz.model;
import jakarta.persistence.*;
@Entity @Table(name="cricket_matches")
public class CricketMatch {
 @Id public String id;
 public String title; public String teamA; public String teamB; public String status="LIVE";
 public int runs; public int wickets; public int legalBalls; public double runRate;
 public int innings=1;
 public CricketMatch() {}
 public CricketMatch(String id,String title,String a,String b){this.id=id;this.title=title;teamA=a;teamB=b;}
 public String overs(){return (legalBalls/6)+"."+(legalBalls%6);}
}
