package com.example.financialextractor.service;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

@Service
public class OcrService {

    public String extractTextFromScannedPdf(MultipartFile file) throws IOException, TesseractException {

        File tempFile = File.createTempFile("upload-", ".pdf");
        file.transferTo(tempFile);

        PDDocument document = PDDocument.load(tempFile);
        PDFRenderer pdfRenderer = new PDFRenderer(document);

        Tesseract tesseract = new Tesseract();

        // IMPORTANT: Set your installed tesseract path
        tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");

        StringBuilder fullText = new StringBuilder();

        for (int page = 0; page < document.getNumberOfPages(); page++) {

            BufferedImage image = pdfRenderer.renderImageWithDPI(page, 300);

            String pageText = tesseract.doOCR(image);
            fullText.append(pageText);
        }

        document.close();
        tempFile.delete();

        return fullText.toString();
    }
}
