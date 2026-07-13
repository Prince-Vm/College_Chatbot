package com.abccollege.chatbot.controller;
import java.util.Map; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import com.abccollege.chatbot.dto.ChatRequest; import com.abccollege.chatbot.service.ChatService;
@RestController @RequestMapping("/api/chat") @CrossOrigin(origins="http://localhost:5173") public class ChatController { private final ChatService chat; public ChatController(ChatService c){chat=c;} @PostMapping public Map<String,String> chat(@Valid @RequestBody ChatRequest request){return chat.answer(request.message());} }
