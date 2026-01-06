package com.ams.pdfgen.service;

import com.lowagie.text.Document;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

@Service
public class PdfGeneratorService {

    /**
     * Convert images in a folder to PDF file
     *
     * @param folderPath
     * @return
     * @throws Exception
     */
    public byte[] convertImagesToPdf(String folderPath) throws Exception {

        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             Stream<Path> paths = Files.walk(Paths.get(folderPath))) {

            // 1. Filter for image files only (jpg, png)
            List<Path> imageFiles = paths
                    .filter(Files::isRegularFile)
                    .filter(path -> {
                        String name = path.toString().toLowerCase();
                        return name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png") || name.endsWith(".gif");
                    })
                    .sorted() // Ensures images appear in alphabetical order
                    .toList();

            // 2. Initialize PDF Document
            Document document = new Document(PageSize.A4, 20, 20, 20, 20);
            PdfWriter.getInstance(document, out);
            document.open();

            for (Path imagePath : imageFiles) {
                // Create Image object
                Image img = Image.getInstance(imagePath.toAbsolutePath().toString());

                // 3. Scale image to fit the page width if it's too large
                img.scaleToFit(PageSize.A4.getWidth() - 40, PageSize.A4.getHeight() - 40);
                img.setAlignment(Image.ALIGN_CENTER);

                document.add(img);
                document.newPage(); // Move to next page for the next image
            }

            document.close();
            return out.toByteArray();
        }
    }
}