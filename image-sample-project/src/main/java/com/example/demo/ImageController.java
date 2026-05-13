package com.example.demo;

import java.io.IOException;
import java.io.InputStream;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.ecm.EcmContentService;
import com.example.demo.ecm.EcmDocumentNotFoundException;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ImageController {

	private static final String DOCUMENT_ID = "1.JPG";

	private final EcmContentService ecmContentService;

	@GetMapping(value = "/1.JPG", produces = MediaType.IMAGE_JPEG_VALUE)
	public ResponseEntity<byte[]> oneJpg() throws IOException {
		byte[] data;
		try (InputStream ecmStream = ecmContentService.openBinaryStream(DOCUMENT_ID)) {
			data = ecmStream.readAllBytes();
		}

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_JPEG_VALUE)
				.header(HttpHeaders.CONTENT_LENGTH, String.valueOf(data.length))
				.body(data);
	}

	@ExceptionHandler(EcmDocumentNotFoundException.class)
	public ResponseEntity<Void> notFound(EcmDocumentNotFoundException ex) {
		return ResponseEntity.notFound().build();
	}
}
