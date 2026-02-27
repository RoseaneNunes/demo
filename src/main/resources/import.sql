INSERT INTO usuario (matricula, senha, nome) VALUES ('2024001', '123456', 'Roseane');
INSERT INTO Sala (nome, bloco, capacidade, status_Sala, tipo) VALUES ('Laboratório de Redes', 'Bloco A', 30, 'LIVRE', 'Laboratório');

INSERT INTO sala (nome, bloco, capacidade, status_Sala, tipo, usuario_id) VALUES ('Auditório Central', 'Bloco C', 150, 'OCUPADO', 'Auditório', 1);

INSERT INTO sala (nome, bloco, capacidade, status_Sala, tipo) VALUES ('Sala 201', 'Bloco B', 12, 'MANUTENCAO', 'Sala');

INSERT INTO sala (nome, bloco, capacidade, status_Sala, tipo) VALUES ('Sala 202', 'Bloco A', 25, 'LIVRE', 'Sala');

INSERT INTO reserva (hora_Inicio, hora_Final, usuario_id, sala_id) VALUES ('2026-02-24 09:00:00', '2026-02-24 11:00:00', 1, 2);
