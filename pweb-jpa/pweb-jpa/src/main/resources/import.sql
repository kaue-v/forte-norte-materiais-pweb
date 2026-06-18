-- Pessoas
INSERT INTO PESSOA_FISICA (id, nome, email, telefone, cpf) VALUES (1, 'João Silva', 'joao@email.com', '63999990001', '111.111.111-11');
INSERT INTO PESSOA_FISICA (id, nome, email, telefone, cpf) VALUES (2, 'Maria Souza', 'maria@email.com', '63999990002', '222.222.222-22');

INSERT INTO PESSOA_JURIDICA (id, nome, email, telefone, razao_social, cnpj) VALUES (3, 'Tech LTDA', 'tech@email.com', '63999990003', 'Tech Soluções LTDA', '00.000.000/0001-00');

-- Produtos
INSERT INTO PRODUTO (descricao, valor) VALUES ('Celular', 1000.00);
INSERT INTO PRODUTO (descricao, valor) VALUES ('Notebook', 3000.00);
INSERT INTO PRODUTO (descricao, valor) VALUES ('Televisão', 4000.00);

-- Vendas com cliente associado
INSERT INTO VENDA (data, id_pessoa) VALUES ('2024-01-15 10:30:00', 1);
INSERT INTO VENDA (data, id_pessoa) VALUES ('2026-12-02 13:00:00', 3);
INSERT INTO VENDA (data, id_pessoa) VALUES ('2025-01-15 10:30:00', 1);


-- Itens
INSERT INTO ITEM (id_venda, produto_id, quantidade) VALUES (1, 2, 2);
INSERT INTO ITEM (id_venda, produto_id, quantidade) VALUES (2, 3, 1);
INSERT INTO ITEM (id_venda, produto_id, quantidade) VALUES (2, 1, 1);
INSERT INTO ITEM (id_venda, produto_id, quantidade) VALUES (3, 2, 1);

-- Roles
INSERT INTO ROLE (id, nome) VALUES (1, 'ROLE_ADMIN');
INSERT INTO ROLE (id, nome) VALUES (2, 'ROLE_USER');

-- Usuarios (senha precisa ser BCrypt)
INSERT INTO USUARIO (id, login, password, id_pessoa) VALUES (1, 'admin', '$2a$10$hmYkt3rPSqpzIW78nxnjkuQzQ.S0UY4oJZzk.Gs0A4FoI5CFfozC6', null);
INSERT INTO USUARIO (id, login, password, id_pessoa) VALUES (2, 'user', '$2a$10$Q5Go0p2z2pbWm7sLpfY/1uHLLz6NYQtYzJCcSYUuZL/6FMOgPtWoi', 1);

-- Associação Usuario x Role
INSERT INTO USUARIO_ROLE (usuario_id, role_id) VALUES (1, 1);
INSERT INTO USUARIO_ROLE (usuario_id, role_id) VALUES (2, 2);

ALTER SEQUENCE pessoa_seq RESTART WITH 10;
ALTER TABLE USUARIO ALTER COLUMN ID RESTART WITH 10;
