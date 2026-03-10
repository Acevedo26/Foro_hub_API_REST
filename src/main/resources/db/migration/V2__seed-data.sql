-- Usuario admin de prueba (password: Admin1234)
INSERT INTO usuarios (nombre, email, contrasena)
VALUES ('Admin', 'admin@forohub.com', '$2a$10$Y50UaMFOxteibQEYLrwuHeehHYfcoafCopUazP/gdXqKw0JQ7EuaK');

-- Cursos de ejemplo
INSERT INTO cursos (nombre, categoria)
VALUES ('Spring Boot 3', 'Backend'),
       ('Java con Spring', 'Backend'),
       ('React', 'Frontend');
