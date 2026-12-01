CREATE TABLE IF NOT EXISTS alunos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    matricula VARCHAR(30) NOT NULL UNIQUE,
    email VARCHAR(120) NOT NULL,
    curso VARCHAR(100) NOT NULL,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO alunos (nome, matricula, email, curso)
VALUES
    ('Ana Beatriz Santos', '2026001', 'ana.santos@ifto.edu.br', 'Informática'),
    ('Carlos Henrique Lima', '2026002', 'carlos.lima@ifto.edu.br', 'Informática'),
    ('Marina Alves Costa', '2026003', 'marina.costa@ifto.edu.br', 'Informática')
ON CONFLICT (matricula) DO NOTHING;
