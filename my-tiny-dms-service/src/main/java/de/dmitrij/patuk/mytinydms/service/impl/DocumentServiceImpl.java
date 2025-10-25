package de.dmitrij.patuk.mytinydms.service.impl;

import de.dmitrij.patuk.mytinydms.domain.Document;
import de.dmitrij.patuk.mytinydms.persistencejpa.DocumentRepository;
import de.dmitrij.patuk.mytinydms.persistencejpa.entity.DocumentEntity;
import de.dmitrij.patuk.mytinydms.service.DocumentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Logger;

@Service
public class DocumentServiceImpl implements DocumentService {
    private final Logger logger = Logger.getLogger(DocumentServiceImpl.class.getName());
    private final DocumentRepository repository;
    public DocumentServiceImpl(DocumentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Document fetchById(UUID id) {
        Optional<DocumentEntity> entity = repository.findById(id);
        if (entity.isPresent()) {
            logger.info("Document with id %s found".formatted(id));
            return map(entity.get());
        }
        logger.info("Document with id %s not found".formatted(id));
        return null;
    }

    private Document map(DocumentEntity entity) {
        var d = new Document();
        d.setId(entity.getId());
        d.setName(entity.getName());
        d.setDescription(entity.getDescription());
        d.setTags(entity.getTags());
        d.setCreatedAt(entity.getCreatedAt());
        d.setUpdatedAt(entity.getUpdatedAt());
        d.setDeletedAt(entity.getDeletedAt());
        d.setData(entity.getData());
        return d;
    }

    @Override
    public Document fetchByName(String name) {
        return null;
    }

    @Override
    public List<Document> fetchByTag(String tag) {
        return List.of();
    }

    @Override
    public List<Document> fetchAll() {
        return List.of();
    }

    @Override
    public Document save(Document document) {
        return null;
    }

    @Override
    public void deleteById(UUID id) {

    }
}
