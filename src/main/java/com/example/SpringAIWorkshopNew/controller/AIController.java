package com.example.SpringAIWorkshopNew.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringAIWorkshopNew.service.AudioService;
import com.example.SpringAIWorkshopNew.service.ChatService;
import com.example.SpringAIWorkshopNew.service.ImageService;

@RestController
public class AIController {

	@Autowired
	private ChatService chatService;
	
	@Autowired
	private AudioService audioService;
	
	@Autowired
	private ImageService imageService;
	
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Cloud Platform!";
	}
	
	@GetMapping("/ask")
	public String askAI(@RequestParam String prompt)
	{
		return chatService.askAI(prompt);
	}
	
	@GetMapping("/generate")
	public ResponseEntity<byte[]> generate(@RequestParam String text) {

	    byte[] audio = audioService.generateSpeech(text);

	    return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=speech.mp3")
	                .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                .body(audio);
	}
	
	@GetMapping("/generate-image")
	public String generateImage(@RequestParam String prompt) {
		return imageService.generateImage(prompt);
	}
	
}


