INSERT INTO FORNECEDOR (cod, nome, data_fundacao, area)
VALUES
(1, 'Cyberdyne Systems', '2001-01-01', 'ANDROIDES'),
(2, 'Wayne Enterprises', '1990-05-15', 'TI');

INSERT INTO COMPRADOR (cod, nome, pais, email)
VALUES
(100, 'John Connor', 'USA', 'john@resistance.org'),
(101, 'Sarah Connor', 'USA', 'sarah@resistance.org');

INSERT INTO TECNOLOGIA (id, modelo, descricao, valor_base, peso, temperatura, fornecedor_cod)
VALUES
(10, 'T-800', 'Android protótipo', 30000, 120, 45, 1),
(11, 'Bat-Armadura', 'Armadura tática de combate', 75000, 85, 32, 2);