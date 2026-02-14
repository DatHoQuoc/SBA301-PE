




INSERT INTO system_accounts (Username, Email, Password, Role, is_active) VALUES
                                                                             ( 'adminsys', 'admin@blindboxes.vn', '@2', 1, 1),
                                                                             ( 'johndoe', 'john@blindboxes.vn', '@2', 4, 1),
                                                                             ( 'modmichel', 'michel@blindboxes.vn', '@2', 2, 1),
                                                                             ( 'vanvan', 'vanavan@blindboxes.vn', '@2',4,  0),
                                                                             ( 'devops', 'dev@blindboxes.vn', '@2', 3, 1);




INSERT INTO blind_box_categories(category_name, Description, rarity_level, price_range) VALUES
                                                                                            ( 'Fantasy', 'Mystical creatures, wizards, and legendary beings.', 'Common to Ultra Rare', '$10 - $60'),
                                                                                            ( 'Gaming', 'Blind boxes featuring characters from popular video games.', 'Common to Epic', '$25 - $70'),
                                                                                            ( 'Sci-Fi', 'Space, futuristic themes, and robotic collectibles.', 'Rare to Legendary', '$30 - $80'),
                                                                                            ( 'Anime', 'Popular anime characters and themed mystery figures.', 'Common to Legendary', '$15 - $100'),
                                                                                            ( 'Steampunk', 'Victorian-era inspired mechanical and fantasy figures.', 'Rare to Epic', '$100 - $190');




INSERT INTO blind_boxes( [name], CategoryID, Rarity, Price, release_date, Stock) VALUES
                                                                                     ( 'Mystic Creatures Series 1', 1, 'Rare', 29.99, '2024-01-15', 150),
                                                                                     ( 'Fantasy Legends', 1, 'Common', 19.99, '2024-02-10', 200),
                                                                                     ( 'Space Explorers', 3, 'Epic', 59.99, '2023-12-05', 50),
                                                                                     ( 'Neon Anime Stars', 4, 'Legendary', 99.99, '2024-03-01', 25);

INSERT INTO blind_boxes ( [name], CategoryID, Rarity, Price, release_date, Stock) VALUES
                                                                                      ( 'Retro Arcade Heroes', 2, 'Common', 24.99, '2024-01-30', 180),
                                                                                      ( 'Mythical Beasts Collection', 1, 'Ultra Rare', 54.99, '2023-10-10', 60),
                                                                                      ( 'Superhero Legends', 3, 'Rare', 39.99, '2024-02-20', 120),
                                                                                      ( 'Steampunk Adventurers', 2, 'Epic', 69.99, '2023-12-15', 40),
                                                                                      ( 'Kawaii Anime Pets', 4, 'Common', 14.99, '2024-03-05', 250);

