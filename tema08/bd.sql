SET NAMES utf8mb4;

CREATE DATABASE IF NOT EXISTS pmdm
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pmdm;

DROP TABLE IF EXISTS videojuegos;

CREATE TABLE videojuegos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    plataforma VARCHAR(100) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO videojuegos (titulo, plataforma, imagen) VALUES
('The Legend of Zelda: Tears of the Kingdom', 'Nintendo Switch', 'https://upload.wikimedia.org/wikipedia/en/f/fb/The_Legend_of_Zelda_Tears_of_the_Kingdom_cover.jpg'),
('Elden Ring', 'PlayStation 5 / PC', 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/1245620/header.jpg'),
('God of War Ragnarök', 'PlayStation 5', 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/2322010/header.jpg'),
('Cyberpunk 2077', 'PC / Xbox Series X', 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/1091500/header.jpg'),
('Super Mario Odyssey', 'Nintendo Switch', 'https://upload.wikimedia.org/wikipedia/en/8/8d/Super_Mario_Odyssey.jpg'),
('Halo Infinite', 'Xbox Series X / PC', 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/1240440/header.jpg'),
('Red Dead Redemption 2', 'PlayStation 4 / PC', 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/1174180/header.jpg'),
('Hollow Knight', 'Multiplataforma', 'https://shared.fastly.steamstatic.com/store_item_assets/steam/apps/367520/header.jpg');