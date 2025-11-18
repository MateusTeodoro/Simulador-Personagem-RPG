create database db_RPG;
use db_rpg;

create table classe(
id_classe int auto_increment primary key,
nome varchar(100) not null,
descricao varchar(100) not null,
papel varchar(100) not null
);

create table habilidade(
id_habilidade int auto_increment primary key,
nome varchar(100) not null,
tipo varchar(100) not null,
descricao varchar(100) not null,
nivel int not null
);

create table personagem(
id_personagem int auto_increment primary key,
nome varchar(100) not null,
raca varchar(100) not null,
vida int not null,
mana int not null,
id_classe int,
foreign key fk_id_classe(id_classe) references classe(id_classe) on update cascade on delete set null
);

create table habilidades_personagem(
id_personagem int not null,
id_habilidade int not null,
foreign key fk_id_personagem(id_personagem) references personagem(id_personagem) on delete cascade on update cascade,
foreign key fk_id_habilidade(id_habilidade) references habilidade(id_habilidade) on delete cascade on update cascade
);

INSERT INTO classe (nome, descricao, papel) VALUES
('Guerreiro', 'Especialista em combate corpo-a-corpo', 'Tank/DPS'),
('Mago', 'Conjurador de magias arcanas', 'DPS Mágico'),
('Ladino', 'Mestre em furtividade e truques', 'DPS Físico');

INSERT INTO habilidade (nome, tipo, descricao, nivel) VALUES
('Bola de Fogo', 'Mágica (Fogo)', 'Lança uma esfera de chamas', 1),
('Ataque Poderoso', 'Física', 'Um golpe devastador com a arma', 2),
('Furtividade', 'Utilidade', 'Permite ao usuário se esconder nas sombras', 1);

INSERT INTO personagem (nome, raca, vida, mana, id_classe) VALUES
('Kael', 'Elfo', 100, 150, 2),  -- Um Mago (ID 2)
('Grog', 'Orc', 160, 40, 1),   -- Um Guerreiro (ID 1)
('Vax', 'Humano', 120, 80, 3);  -- Um Ladino (ID 3)

INSERT INTO habilidades_personagem (id_personagem, id_habilidade) VALUES
(1, 1), -- Kael (Personagem 1) aprende 'Bola de Fogo' (Habilidade 1)
(2, 2), -- Grog (Personagem 2) aprende 'Ataque Poderoso' (Habilidade 2)
(3, 3); -- Vax (Personagem 3) aprende 'Furtividade' (Habilidade 3)