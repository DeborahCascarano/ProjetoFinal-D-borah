select * from usuario

ALTER TABLE usuario
ADD COLUMN email VARCHAR(150) UNIQUE;

UPDATE usuario SET email = 'admin@teste.com' WHERE username = 'admin';
UPDATE usuario SET email = 'debs@teste.com' WHERE username = 'debs';
ALTER TABLE usuario
ALTER COLUMN email SET NOT NULL;