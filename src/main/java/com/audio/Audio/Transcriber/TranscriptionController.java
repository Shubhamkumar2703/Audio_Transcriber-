package com.audio.Audio.Transcriber;

import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.ai.openai.api.OpenAiAudioApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
@RequestMapping("/api/transcribe")
public class TranscriptionController {

    private final OpenAiAudioTranscriptionModel transcriptionModel;

    public TranscriptionController(@Value("${spring.ai.openai.api-key}") String apikey) {
        OpenAiAudioApi openAiAudioApi = new OpenAiAudioApi(apikey);
        this.transcriptionModel = new OpenAiAudioTranscriptionModel(openAiAudioApi);
    }

   public ResponseEntity<String> transcribeAudio(
           @RequestParam("file")MultipartFile file){
       File tempFile = File.createTempFile("audio", "wav");
       file.transferTo(tempFile);

       var transcriptionOptions = OpenAiAudioTranscriptionOptions.builder()
               .withResponseFormat(OpenAiAudioApi.TranscriptResponseFormat.TEXT)
               .withTempeerature(0f)
               .build();
   }


}
