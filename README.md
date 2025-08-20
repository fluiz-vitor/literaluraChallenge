# Literalura - Sistema de Gerenciamento de Livros

## Descrição

Literalura é uma aplicação Spring Boot que permite buscar, gerenciar e consultar informações sobre livros através da API do Gutenberg Project. O sistema oferece funcionalidades para buscar livros por título, listar autores, filtrar por idioma e encontrar autores vivos em determinados anos.

## Funcionalidades

- 🔍 **Busca de Livros**: Busca livros por título na API do Gutenberg
- 📚 **Listagem de Livros**: Exibe todos os livros cadastrados ordenados por downloads
- 👥 **Gerenciamento de Autores**: Lista autores registrados com informações biográficas
- 📅 **Autores por Período**: Encontra autores vivos em anos específicos
- 🌍 **Filtro por Idioma**: Lista livros por idioma (Inglês, Espanhol, Francês, Italiano, Português)
- 🔎 **Busca Exata**: Busca livros por título exato no banco de dados

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.3**
- **Spring Data JPA**
- **PostgreSQL 16**
- **Jackson** (para conversão JSON)
- **Maven**

## Pré-requisitos

- Java 21 ou superior
- Maven 3.6+
- PostgreSQL 12+
- Conexão com internet (para acessar a API do Gutenberg)

## Instalação e Configuração

### 1. Instalar PostgreSQL

```bash
# Atualizar repositórios
sudo apt update

# Instalar PostgreSQL
sudo apt install -y postgresql postgresql-contrib

# Verificar se o serviço está rodando
sudo systemctl status postgresql
```

### 2. Configurar Banco de Dados

```bash
# Criar banco de dados
sudo -u postgres psql -c "CREATE DATABASE literalura_db;"

# Criar usuário
sudo -u postgres psql -c "CREATE USER literalura_user WITH PASSWORD 'literalura123';"

# Conceder privilégios
sudo -u postgres psql -c "GRANT ALL PRIVILEGES ON DATABASE literalura_db TO literalura_user;"
```

### 3. Configurar Variáveis de Ambiente (Opcional)

Se preferir usar variáveis de ambiente, configure:

```bash
export DB_USER=literalura_user
export DB_PASSWORD=literalura123
```

### 4. Compilar e Executar

```bash
# Clonar o repositório
git clone <url-do-repositorio>
cd literalura-challenge-main

# Compilar o projeto
mvn clean compile

# Executar a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`

## Estrutura do Projeto

```
src/main/java/com/br/challenge/literalura/
├── LiteraluraApplication.java          # Classe principal
├── controler/
│   └── Main.java                      # Controlador do menu
├── model/
│   ├── AutorInfo.java                 # Entidade Autor
│   ├── Autores.java                   # Record para API
│   ├── Dados.java                     # Record para resposta da API
│   ├── Languages.java                 # Enum de idiomas
│   ├── Livro.java                     # Entidade Livro
│   └── LivroInfo.java                 # Record para API
├── repository/
│   └── LivroRepository.java           # Repositório JPA
└── service/
    ├── ConsumoApi.java                # Cliente HTTP
    ├── ConverteDados.java             # Conversor JSON
    ├── IConverteDados.java            # Interface do conversor
    └── LivroService.java              # Lógica de negócio
```

## API Externa

A aplicação utiliza a API do Gutenberg Project:
- **URL Base**: https://gutendex.com/books/
- **Endpoint de Busca**: `?search={titulo}`
- **Formato**: JSON

## Idiomas Suportados

- **en** - Inglês
- **es** - Espanhol
- **fr** - Francês
- **it** - Italiano
- **pt** - Português

## Como Usar

### 1. Iniciar a Aplicação

```bash
mvn spring-boot:run
```

### 2. Usar o Menu Interativo

A aplicação exibirá um menu com as seguintes opções:

```
============ LITERALURA ============
1 - Buscar livro por título
2 - Listar livros registrados
3 - Listar autores registrados
4 - Listar autores vivos em um determinado ano
5 - Listar livros por idioma
6 - Buscar livro por título exato
0 - Sair
====================================
```

### 3. Exemplos de Uso

#### Buscar um Livro
1. Selecione opção 1
2. Digite o título: "Pride and Prejudice"
3. O sistema buscará na API e salvará no banco

#### Listar Autores Vivos em 1800
1. Selecione opção 4
2. Digite o ano: 1800
3. O sistema mostrará todos os autores vivos nesse ano

#### Filtrar por Idioma
1. Selecione opção 5
2. Escolha o código do idioma (ex: "en" para inglês)
3. O sistema listará todos os livros nesse idioma

## Configurações

### Banco de Dados

As configurações do banco estão em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura_db
spring.datasource.username=literalura_user
spring.datasource.password=literalura123
```

### Logs

Para ver logs detalhados, as configurações estão em:

```properties
logging.level.org.hibernate.SQL=DEBUG
logging.level.com.br.challenge.literalura=DEBUG
```

## Comandos Úteis

### Verificar Status do PostgreSQL
```bash
sudo systemctl status postgresql
```

### Iniciar/Parar PostgreSQL
```bash
sudo systemctl start postgresql
sudo systemctl stop postgresql
```

### Acessar PostgreSQL
```bash
sudo -u postgres psql
```

### Verificar Conexão com o Banco
```bash
psql -h localhost -U literalura_user -d literalura_db
```

## Solução de Problemas

### Erro de Conexão com Banco
- Verifique se o PostgreSQL está rodando: `sudo systemctl status postgresql`
- Confirme as credenciais no `application.properties`
- Verifique se o banco `literalura_db` existe

### Erro de Compilação
- Verifique se o Java 21 está instalado: `java -version`
- Verifique se o Maven está instalado: `mvn -version`

### Erro de API Externa
- Verifique sua conexão com a internet
- A API do Gutenberg pode estar temporariamente indisponível

## Contribuição

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

## Contato

Para dúvidas ou sugestões, entre em contato através dos canais disponíveis.
