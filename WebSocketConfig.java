package com.krikbuzz.config;
import org.springframework.context.annotation.Configuration; import org.springframework.web.socket.*; import org.springframework.web.socket.config.annotation.*; import org.springframework.web.socket.handler.TextWebSocketHandler; import java.util.concurrent.CopyOnWriteArraySet;
@Configuration @EnableWebSocket public class WebSocketConfig implements WebSocketConfigurer {
 public static final CopyOnWriteArraySet<WebSocketSession> CLIENTS=new CopyOnWriteArraySet<>();
 @Override public void registerWebSocketHandlers(WebSocketHandlerRegistry r){r.addHandler(new HubHandler(),"/ws").setAllowedOrigins("*");}
 public static void broadcast(String matchId,String json){for(WebSocketSession s:CLIENTS){try{if(s.isOpen()&&(s.getUri()==null||s.getUri().getQuery()==null||s.getUri().getQuery().contains("matchId="+matchId)))s.sendMessage(new TextMessage(json));}catch(Exception ignored){}}}
 static class HubHandler extends TextWebSocketHandler{public void afterConnectionEstablished(WebSocketSession s){CLIENTS.add(s);}public void afterConnectionClosed(WebSocketSession s,CloseStatus c){CLIENTS.remove(s);}}
}
