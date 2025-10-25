package de.dmitrij.patuk.mytinydms.web.document;

import de.dmitrij.patuk.mytinydms.domain.Document;
import de.dmitrij.patuk.mytinydms.service.DocumentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private final Logger logger = Logger.getLogger(DocumentController.class.getName());


    private final DocumentService documentService;
    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping("/{documentId}")
    public Document fetchDocument(@PathVariable("documentId") UUID documentId) {
        logger.info("Fetching document: " + documentId);
        return documentService.fetchById(documentId);
    }
}
