-- Ejecutar UNA vez sobre las tablas ya creadas (no borra ni cambia datos).
ALTER TABLE temas ADD (motivo_baneo VARCHAR2(500 CHAR));
ALTER TABLE comentarios ADD (motivo_baneo VARCHAR2(500 CHAR));
