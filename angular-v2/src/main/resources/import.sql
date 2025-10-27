INSERT INTO livres (identifiant, titre, auteur, description, dateSortie, note) VALUES
(101, 'Le Chant des Étoiles', 'A. Dumas', 'Un voyage intergalactique à travers les âges', '2020-03-15', 4.5),
(102, 'Les Brumes de l’Oubli', 'C. Brontë', 'Une romance perdue dans les brumes du passé', '2019-11-02', 4.2),
(103, 'L’Éveil des Titans', 'J. Verne', 'Une aventure mythologique moderne', '2021-06-21', 4.8),
(104, 'Fragments de Vérité', 'M. Yourcenar', 'Réflexions philosophiques sur l’identité', '2018-09-10', 4.0),
(105, 'La Dernière Oracle', 'S. Lem', 'Science-fiction et prophéties technologiques', '2022-01-05', 4.6),
(106, 'Les Jardins Suspendus', 'R. Kipling', 'Poésie et nature dans un monde oublié', '2017-07-30', 3.9),
(107, 'Chroniques du Néant', 'E. Poe', 'Horreur psychologique et mystères cosmiques', '2020-10-31', 4.7),
(108, 'Le Labyrinthe des Âmes', 'G. Orwell', 'Thriller dystopique dans un monde surveillé', '2023-04-12', 4.3),
(109, 'L’Art de la Fugue', 'B. Bach', 'Essai musical et introspectif', '2016-12-01', 3.8),
(110, 'Les Couleurs du Silence', 'V. Woolf', 'Exploration sensorielle du silence et du son', '2021-08-19', 4.4);

INSERT INTO commentaires (identifiant, identifiantLivre, auteur, contenu, dateCreation) VALUES
(1, 101, 'Lucie', 'Un chef-d’œuvre interstellaire, j’ai adoré chaque page.', '2020-04-01'),
(2, 101, 'Marc', 'Très original, mais parfois difficile à suivre.', '2020-04-15'),

(3, 102, 'Claire', 'Une romance poignante, magnifiquement écrite.', '2019-11-10'),
(4, 102, 'Julien', 'L’ambiance est envoûtante, j’ai été transporté.', '2019-11-20'),
(5, 102, 'Sophie', 'Un peu lent au début, mais très émouvant.', '2019-12-01'),

(6, 103, 'Nicolas', 'Une aventure palpitante, digne de Verne.', '2021-06-25'),
(7, 103, 'Emma', 'Les Titans sont fascinants, j’ai adoré.', '2021-07-02'),

(8, 104, 'Théo', 'Un livre qui pousse à réfléchir profondément.', '2018-09-15'),
(9, 104, 'Isabelle', 'Très philosophique, mais parfois complexe.', '2018-09-22'),
(10, 104, 'Antoine', 'Une lecture exigeante mais enrichissante.', '2018-10-01'),

(11, 105, 'Camille', 'Une vision futuriste captivante.', '2022-01-10'),
(12, 105, 'David', 'Les prophéties technologiques sont troublantes.', '2022-01-20'),

(13, 106, 'Julie', 'Poétique et apaisant, un vrai bijou.', '2017-08-05'),
(14, 106, 'Paul', 'Un monde oublié qui fait rêver.', '2017-08-12'),
(15, 106, 'Alice', 'Très beau mais un peu trop descriptif.', '2017-08-20'),

(16, 107, 'Hugo', 'Effrayant et fascinant à la fois.', '2020-11-05'),
(17, 107, 'Marine', 'Une plongée dans le néant psychologique.', '2020-11-10'),

(18, 108, 'Benoît', 'Un thriller dystopique très bien construit.', '2023-04-15'),
(19, 108, 'Elise', 'Orwell n’a rien perdu de sa pertinence.', '2023-04-20'),
(20, 108, 'Romain', 'Un peu trop sombre pour moi.', '2023-04-25'),

(21, 109, 'Chloé', 'Une introspection musicale très originale.', '2016-12-05'),
(22, 109, 'Thomas', 'Bach revisité avec beaucoup de sensibilité.', '2016-12-10'),

(23, 110, 'Valérie', 'Une expérience sensorielle unique.', '2021-08-25'),
(24, 110, 'Adrien', 'Le silence devient presque palpable.', '2021-08-30'),
(25, 110, 'Manon', 'Très poétique, j’ai adoré.', '2021-09-05'),
(26, 110, 'Georges', 'Un livre qui m’a surpris par sa profondeur.', '2021-09-10');

