package com.example.pdfdemo.controller;

import com.example.pdfdemo.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class PdfController {

    @Autowired
    private PdfService pdfService;

    // Arabic invoice
    @GetMapping("/pdf/invoice-ar")
    public ResponseEntity<byte[]> generateArabicInvoice() throws Exception {
        Map<String, Object> params = new HashMap<>();
        params.put("name", "الطاف شيخ");
        params.put("date", "١٩-سبتمبر-٢٠٢٥");
        params.put("amount", "١٥٠٠ ر.س");
        params.put("items", List.of("منتج ١", "منتج ٢", "منتج ٣"));

        byte[] pdfBytes = pdfService.generatePdf(params, "template");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=invoice-ar.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    // English invoice
    @GetMapping("/pdf/invoice-en")
    public ResponseEntity<byte[]> generateEnglishInvoice() throws Exception {
        Map<String, Object> params = new HashMap<>();
        params.put("name", "Altaf Shaikh");
        params.put("date", "19-September-2025");
        params.put("amount", "1500 USD");
        params.put("items", List.of("Product A", "Product B", "Product C"));

        byte[] pdfBytes = pdfService.generatePdf(params, "template-en");

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=invoice-en.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}
