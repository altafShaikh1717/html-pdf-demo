package com.example.pdfdemo.service;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Map;

@Service
public class PdfService {
	private final TemplateEngine templateEngine;

	public PdfService(TemplateEngine templateEngine) {
		this.templateEngine = templateEngine;
	}

	public static String removeBOM(String html) {
		if (html.startsWith("\uFEFF")) {
			html = html.substring(1);
		}
		return html.trim(); // also remove leading whitespace
	}

//	public byte[] generatePdf(Map<String, Object> params, String templateName) throws Exception {
//		Context context = new Context();
//		context.setVariables(params);
//		String html = templateEngine.process(templateName, context);
//
//		try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
//			PdfRendererBuilder builder = new PdfRendererBuilder();
//			builder.useFastMode();
//
//			// Arabic font (only loaded if needed)
////			File fontFile = new File("src/main/resources/fonts/Amiri-Regular.ttf");
////			if (fontFile.exists()) {
////				builder.useFont(fontFile, "Amiri");
////			}
//
//			builder.withHtmlContent(html, null);
//			builder.toStream(os);
//			builder.run();
//
//			return os.toByteArray();
//		}
//	}

	public byte[] generatePdf(Map<String, Object> params, String templateName) throws Exception {
		Context context = new Context();
		context.setVariables(params);

		// Process Thymeleaf template
		String html = templateEngine.process(templateName, context);

		// Remove BOM and leading whitespace
		html = removeBOM(html);

		try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
			PdfRendererBuilder builder = new PdfRendererBuilder();
			builder.useFastMode();

			// Set base URI for relative resources
			String baseUri = this.getClass().getResource("/templates/").toExternalForm();

			builder.withHtmlContent(html, baseUri);

			// Optional: Arabic font
			File fontFile = new File("src/main/resources/fonts/Amiri-Regular.ttf");
			if (fontFile.exists())
				builder.useFont(fontFile, "Amiri");

			builder.toStream(os);
			builder.run();

			return os.toByteArray();
		}
	}

}
