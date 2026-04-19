package com.example.SpringAIWorkshopNew.service;

import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.audio.speech.SpeechPrompt;
import org.springframework.ai.openai.audio.speech.SpeechResponse;
import org.springframework.stereotype.Service;

@Service
public class AudioService {


	 private final OpenAiAudioSpeechModel speechModel;

	    public AudioService(OpenAiAudioSpeechModel speechModel) {
	        this.speechModel = speechModel;
	    }

	    public byte[] generateSpeech(String text) {

	        SpeechPrompt prompt = new SpeechPrompt(text);

	        SpeechResponse response = speechModel.call(prompt);

	        return response.getResult().getOutput();
	    }
}
