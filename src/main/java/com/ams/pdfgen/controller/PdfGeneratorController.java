package com.ams.pdfgen.controller;

import com.ams.pdfgen.service.PdfGeneratorService;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class PdfGeneratorController {

    private final PdfGeneratorService pdfGeneratorService;

    public PdfGeneratorController(PdfGeneratorService pdfGeneratorService) {
        this.pdfGeneratorService = pdfGeneratorService;
    }

    @GetMapping("/convert-folder")
    public ResponseEntity<byte[]> convertFolderToPdf(@RequestParam String path) throws Exception {

        // 1. Get the folder name (e.g., "vacation_photos")
        String folderName = getFolderName(path);

        // 2. Generate the PDF bytes
        byte[] pdfBytes = pdfGeneratorService.convertImagesToPdf(path);

        // 3. Create the filename (e.g., "vacation_photos.pdf")
        String fileName = folderName + ".pdf";

        // 4. Build the response
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    /**
     * Get the folder name from the folder path
     *
     * @param folderPath
     * @return String
     */
    public String getFolderName(String folderPath) {
        Path path = Paths.get(folderPath);
        // Returns the name of the last element in the path (the folder name)
        return path.getFileName().toString();
    }
}
