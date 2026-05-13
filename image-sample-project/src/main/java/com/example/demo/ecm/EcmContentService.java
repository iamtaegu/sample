package com.example.demo.ecm;

import java.io.IOException;
import java.io.InputStream;

/**
 * ECM에 보관된 문서 본문을 바이트 스트림으로 조회한다.
 * 실제 환경에서는 ECM SDK가 반환하는 {@link InputStream}(예: getContentStream())을 그대로 넘기는 형태로 구현한다.
 */
public interface EcmContentService {

	/**
	 * @param documentId ECM 문서 식별자 (예: "1.JPG")
	 * @return 본문 스트림. MVC가 응답 전송 후 닫는다고 가정할 때 {@link org.springframework.core.io.InputStreamResource}에 전달 가능.
	 * @throws EcmDocumentNotFoundException 해당 문서가 없을 때
	 * @throws IOException ECM 또는 네트워크 I/O 오류
	 */
	InputStream openBinaryStream(String documentId) throws IOException;

	/**
	 * ECM 메타데이터에 있는 본문 길이. 알 수 없으면 {@code -1}(응답에서 Content-Length 생략 가능).
	 */
	default long contentLength(String documentId) throws IOException {
		return -1L;
	}
}
