package com.example.demo;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Base64;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.example.demo.ecm.EcmContentService;
import com.example.demo.ecm.EcmDocumentNotFoundException;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ImagePreviewController {

	private static final String DOCUMENT_ID = "1.JPG";

	/** 페이지 하단에 표시할 바이트(10진) 상한 — 전체 길이는 별도 표기 */
	private static final int MAX_BYTES_ON_PAGE = 4096;

	private final EcmContentService ecmContentService;

	@GetMapping("/preview")
	public String preview(Model model) throws IOException {
		byte[] data;
		try (InputStream in = ecmContentService.openBinaryStream(DOCUMENT_ID)) {
			data = in.readAllBytes();
		}

		model.addAttribute("documentId", DOCUMENT_ID);

		String dataUri = "data:" + MediaType.IMAGE_JPEG_VALUE + ";base64,"
				+ Base64.getEncoder().encodeToString(data);
		model.addAttribute("imageDataUri", dataUri);

		if (data.length <= MAX_BYTES_ON_PAGE) {
			model.addAttribute("byteListing", Arrays.toString(data));
		}
		else {
			model.addAttribute("byteListing",
					Arrays.toString(Arrays.copyOfRange(data, 0, MAX_BYTES_ON_PAGE))
							+ " ... (총 " + data.length + " bytes 중 앞 " + MAX_BYTES_ON_PAGE + " bytes만 표시)");
		}

		return "image-preview";
	}

	@ExceptionHandler(EcmDocumentNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String documentNotFound() {
		return "image-not-found";
	}
}
