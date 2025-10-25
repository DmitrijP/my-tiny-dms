INSERT INTO document_metadata (id, name, description, created_at)
values('c831748d-3c82-41e7-a79e-a4e5757bfc41', 'test.txt', '',
       '2025-06-15T14:30:00+02:00');

INSERT INTO document_tags (document_id, tag) values
    ('c831748d-3c82-41e7-a79e-a4e5757bfc41', 'text'),
    ('c831748d-3c82-41e7-a79e-a4e5757bfc41', 'hallo'),
    ('c831748d-3c82-41e7-a79e-a4e5757bfc41', 'sci-fi');
