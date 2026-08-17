package com.record.services;




import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.record.dtos.ExtractionResultDto;

import java.io.IOException;

@Service
public class DocumentIntelligenceService {
    private final ChatClient chatClient;

    public DocumentIntelligenceService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public ExtractionResultDto extractDataFromPdf(MultipartFile file) {
        try {
            PDDocument document = PDDocument.load(file.getInputStream());
            PDFTextStripper stripper = new PDFTextStripper();
            String pdfText = stripper.getText(document);
            document.close();

            if (pdfText.isBlank()) return new ExtractionResultDto("Unknown", "Unknown", "Unknown");

            String systemPrompt = """
                You are an expert medical record data extraction assistant.
                Read the provided text. Extract the Patient Name, Date of Birth (DOB), and any Invoice Amount.
                """;

            return chatClient.prompt()
                    .system(systemPrompt)
                    .user(pdfText)
                    .call()
                    .entity(ExtractionResultDto.class);

        } catch (IOException e) {
            e.printStackTrace();
            return new ExtractionResultDto("Error", "Error", "Error");
        }
    }
}