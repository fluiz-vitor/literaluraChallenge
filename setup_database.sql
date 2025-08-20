-- Script para configurar o banco de dados Literalura
-- Execute este script como usuário postgres

-- 1. Criar o banco de dados (se não existir)
CREATE DATABASE literalura_db;

-- 2. Conectar ao banco de dados literalura_db
\c literalura_db;

-- 3. Criar o usuário literalura_user (se não existir)
CREATE USER literalura_user WITH PASSWORD 'literalura123';

-- 4. Conceder privilégios ao usuário
GRANT ALL PRIVILEGES ON DATABASE literalura_db TO literalura_user;
GRANT ALL PRIVILEGES ON SCHEMA public TO literalura_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO literalura_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO literalura_user;
GRANT ALL PRIVILEGES ON ALL FUNCTIONS IN SCHEMA public TO literalura_user;

-- 5. Definir o usuário como proprietário do schema public
ALTER SCHEMA public OWNER TO literalura_user;

-- 6. Garantir que o usuário pode criar tabelas no schema public
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO literalura_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO literalura_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON FUNCTIONS TO literalura_user;
