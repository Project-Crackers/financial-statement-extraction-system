package com.example.financialextractor.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class PdfService {

    public String extractText(MultipartFile file) throws IOException {

        File convFile = File.createTempFile("uploaded-", ".pdf");
        file.transferTo(convFile);

        PDDocument document = PDDocument.load(convFile);

        PDFTextStripper pdfStripper = new PDFTextStripper();
        String text = pdfStripper.getText(document);

        document.close();
        convFile.delete();

        return text;
    }
}
