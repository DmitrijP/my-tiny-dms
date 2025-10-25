package de.dmitrij.patuk.mytinydms.service;

import de.dmitrij.patuk.mytinydms.domain.Document;

import java.util.List;
import java.util.UUID;

public interface DocumentService {
    Document fetchById(UUID id);
    Document fetchByName(String name);
    List<Document> fetchByTag(String tag);
    List<Document> fetchAll();
    Document save(Document document);
    void deleteById(UUID id);
}
