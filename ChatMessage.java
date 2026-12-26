package com.krikbuzz.model;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="chat_messages")
public class ChatMessage {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String matchId; public Long userId; public String displayName;
 @Column(length=500) public String text; public Instant createdAt=Instant.now();
 public ChatMessage() {}
}
