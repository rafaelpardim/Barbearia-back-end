INSERT INTO usuarios (nome, email, senha, telefone, perfil, ativo)
VALUES (
  'Cliente Teste',
  'cliente@barbearia.com',
  '$2a$10$7EqJtq98hPqEX7fNZaFWoOhiTLK9qhzBN.VfLeNm61T7N.BZQ1M5C',
  '34999999999',
  'CLIENTE',
  true
)
ON CONFLICT (email) DO NOTHING;