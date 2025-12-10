-- Inserção de Tutores
INSERT INTO tutor (cpf, nome, telefone, email) VALUES
('111.111.111-11', 'Ana Paula Silva', '(11) 98765-4321', 'ana.paula@email.com'),
('222.222.222-22', 'Bruno Costa', '(21) 99887-7665', 'bruno.costa@email.com');

-- Inserção de Pets
-- Pet 1 (Tutor 1) - Vacinado
INSERT INTO pet (nome, data_nascimento, especie, raca, vacinacao_em_dia, tutor_id) VALUES
('Rex', '2020-05-15', 'Cachorro', 'Labrador', TRUE, 1),
('Miau', '2022-01-20', 'Gato', 'Siamês', TRUE, 1);

-- Pet 3 (Tutor 2) - Não Vacinado
INSERT INTO pet (nome, data_nascimento, especie, raca, vacinacao_em_dia, tutor_id) VALUES
('Thor', '2019-11-01', 'Cachorro', 'Pastor Alemão', FALSE, 2);

-- Inserção de Veterinários
INSERT INTO veterinario (crmv, nome, especialidade) VALUES
('12345/SP', 'Dr. João Almeida', 'Clínica Geral'),
('67890/RJ', 'Dra. Maria Oliveira', 'Dermatologia');

-- Inserção de Atendimentos
-- Atendimento 1 (Pet 1, Veterinário 1)
INSERT INTO atendimento (data_hora, valor, observacoes, status, pet_id) VALUES
(NOW(), 150.00, 'Consulta de rotina. Tudo ok.', 'CONCLUIDO', 1);

-- Atendimento 2 (Pet 2, Veterinário 1 e 2)
INSERT INTO atendimento (data_hora, valor, observacoes, status, pet_id) VALUES
(NOW() + INTERVAL '1' HOUR, 250.00, 'Suspeita de alergia. Exames solicitados.', 'EM_ANDAMENTO', 2);

-- Inserção na tabela de ligação N:N
INSERT INTO atendimento_veterinario (atendimento_id, veterinario_id) VALUES
(1, 1),
(2, 1),
(2, 2);
