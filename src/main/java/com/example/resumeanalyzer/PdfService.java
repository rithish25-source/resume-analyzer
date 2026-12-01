package com.example.resumeanalyzer;

import java.io.IOException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PdfService {

    public String extractText(MultipartFile file) {
        if (file.isEmpty()) {
            throw new InvalidInputException("Please choose a PDF file.");
        }
        try (PDDocument document = Loader.loadPDF(file.getBytes())) {
            String text = new PDFTextStripper().getText(document).trim();
            if (text.isEmpty()) {
                throw new InvalidInputException(
                        "No text found. Scanned or image-only PDFs are not supported.");
            }
            return text;
        } catch (IOException e) {
            throw new InvalidInputException("Could not read this file. Upload a valid, unlocked PDF.");
        }
    }
}
