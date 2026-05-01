INSERT INTO usuarios_login (username, password) 
SELECT 'Azul', '100522'
WHERE NOT EXISTS (
    SELECT 1 FROM usuarios_login WHERE username = 'Azul'
);