package com.example.demo.ecm;

import java.io.IOException;
import java.io.InputStream;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

/**
 * ECM 연동 대신, classpath 리소스 스트림으로 동일한 "바이트 스트림 조회" 시나리오를 재현한다.
 */
@Service
public class StubEcmContentService implements EcmContentService {

	private static final String STUB_ECM_OBJECT_KEY = "1.JPG";
	private static final String CLASSPATH_FALLBACK = "static/1.JPG";

	@Override
	public InputStream openBinaryStream(String documentId) throws IOException {
		if (documentId == null || !STUB_ECM_OBJECT_KEY.equalsIgnoreCase(documentId)) {
			throw new EcmDocumentNotFoundException(String.valueOf(documentId));
		}
		ClassPathResource resource = new ClassPathResource(CLASSPATH_FALLBACK);
		if (!resource.exists()) {
			throw new EcmDocumentNotFoundException(documentId);
		}
		return resource.getInputStream();
	}

	@Override
	public long contentLength(String documentId) throws IOException {
		if (documentId == null || !STUB_ECM_OBJECT_KEY.equalsIgnoreCase(documentId)) {
			throw new EcmDocumentNotFoundException(String.valueOf(documentId));
		}
		ClassPathResource resource = new ClassPathResource(CLASSPATH_FALLBACK);
		if (!resource.exists()) {
			throw new EcmDocumentNotFoundException(documentId);
		}
		return resource.contentLength();
	}
}
