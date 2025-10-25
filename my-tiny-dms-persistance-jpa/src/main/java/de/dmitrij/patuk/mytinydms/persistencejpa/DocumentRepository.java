package de.dmitrij.patuk.mytinydms.persistencejpa;

import de.dmitrij.patuk.mytinydms.persistencejpa.entity.DocumentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DocumentRepository extends JpaRepository<DocumentEntity, UUID> {
}
