package com.example.demo.ecm;

public class EcmDocumentNotFoundException extends RuntimeException {

	public EcmDocumentNotFoundException(String documentId) {
		super("ECM document not found: " + documentId);
	}
}
