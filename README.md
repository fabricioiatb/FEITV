# FEITV
leonardo - fabricio - projeto CCM320 - DESENVOLVIMENTO DE SOFTWARE ORIENTADO A OBJETOS

## Tecnologias

- Java
- Swing (interface gráfica)
- JDBC + PostgreSQL (banco de dados)
- Padrão MVC

---

## Estrutura do Projeto

O projeto segue o padrão MVC dividido em quatro pacotes:

**model** — classes que representam os dados do sistema:
- `Situacao` — interface com o método getSituacao()
- `Video` — classe abstrata base para Filme e Serie
- `Filme` — herda de Video, tem duração em minutos
- `Serie` — herda de Video e implementa Situacao, tem temporadas e episódios
- `Usuario` — dados do usuário logado
- `ListaReproducao` — lista de vídeos favoritos do usuário

**view** — telas da aplicação feitas com Swing:
- `TelaLogin` — tela inicial de autenticação
- `TelaCadastro` — cadastro de novo usuário
- `TelaPrincipal` — tela principal com filmes e séries separados
- `TelaFavoritos` — gerenciamento de listas de reprodução
- `TelaAdmin` — painel do administrador
- `TelaCadastroVideo` — cadastro de filmes e séries pelo admin

**controller** — regras de negócio e validações:
- `ControleLogin` — autentica o usuário
- `ControleCadastro` — valida e cadastra novo usuário
- `ControlePrincipal` — busca, curtidas e listas
- `ControleFavoritos` — gerencia listas de reprodução
- `ControleAdmin` — operações administrativas

**dao** — acesso ao banco de dados:
- `Conexao` — abre a conexão com o PostgreSQL
- `UsuarioDAO` — operações na tabela usuario
- `VideoDAO` — operações na tabela video
- `CurtidaDAO` — operações na tabela curtida
- `ListaDAO` — operações nas tabelas lista_reproducao e lista_video

---

## Banco de Dados

Tabelas utilizadas:

```
usuario         — id, nome, email, senha, is_admin
video           — id, titulo, descricao, ano, genero, tipo,
                  duracao_minutos, num_temporadas, num_episodios, total_curtidas
curtida         — id, usuario_id, video_id
lista_reproducao — id, nome, usuario_id
lista_video     — lista_id, video_id
```

---

## Como rodar

1. Instale o PostgreSQL e crie um banco chamado `FeiTV`
2. Execute o script SQL para criar as tabelas e inserir o admin padrão
3. Abra o projeto no NetBeans
4. Adicione o driver JDBC do PostgreSQL em Libraries
5. Se necessário, ajuste a senha em `dao/Conexao.java`
6. Execute `view/TelaLogin.java`

Credenciais do administrador:
- Email: admin@feitv.com
- Senha: admin123

---

## Funcionalidades

Usuário comum:
- Cadastro e login
- Busca de filmes e séries por nome
- Curtir e descurtir vídeos
- Criar, renomear e excluir listas de reprodução
- Adicionar e remover vídeos das listas

Administrador:
- Cadastrar e excluir filmes e séries
- Consultar usuários cadastrados
- Ver top 5 vídeos mais curtidos
- Ver total de usuários e vídeos

---

## Conceitos de OO utilizados

- Herança: Filme e Serie herdam de Video
- Abstração: Video é abstrata com método getTipo() abstrato
- Interface: Serie implementa Situacao
- Polimorfismo: listas do tipo List<Video> armazenam Filme e Serie
- Encapsulamento: atributos privados com getters e setters
- MVC: separação clara entre interface, lógica e banco de dados

---

## Integrante

| Nome | RA |
|---|---|
| Fabricio Freitas | 52.125.005-0 |
| Leonardo Lopes | 52.125.022-5 |

---

**CCM320 – Desenvolvimento de Software Orientado a Objetos**
Profa. Dra. Gabriela Oliveira Biondi — FEI






https://youtu.be/1esYiO38g2U





## SQL 


CREATE TABLE usuario (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(100) NOT NULL,
    is_admin BOOLEAN DEFAULT FALSE
);

CREATE TABLE video (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descricao TEXT,
    ano INTEGER,
    genero VARCHAR(50),
    tipo VARCHAR(10) NOT NULL CHECK (tipo IN ('filme', 'serie')),
    duracao_minutos INTEGER,
    num_temporadas INTEGER,
    num_episodios INTEGER,
    total_curtidas INTEGER DEFAULT 0
);

CREATE TABLE curtida (
    id SERIAL PRIMARY KEY,
    usuario_id INTEGER REFERENCES usuario(id) ON DELETE CASCADE,
    video_id INTEGER REFERENCES video(id) ON DELETE CASCADE,
    UNIQUE(usuario_id, video_id)
);

CREATE TABLE lista_reproducao (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    usuario_id INTEGER REFERENCES usuario(id) ON DELETE CASCADE
);

CREATE TABLE lista_video (
    lista_id INTEGER REFERENCES lista_reproducao(id) ON DELETE CASCADE,
    video_id INTEGER REFERENCES video(id) ON DELETE CASCADE,
    PRIMARY KEY (lista_id, video_id)
);

INSERT INTO usuario (nome, email, senha, is_admin)
VALUES ('Administrador', 'admin@feitv.com', 'admin123', TRUE);

INSERT INTO video (titulo, descricao, ano, genero, tipo, duracao_minutos, total_curtidas) VALUES
('Inception', 'Um ladrão que rouba segredos corporativos através de sonhos.', 2010, 'Ficção Científica', 'filme', 148, 0),
('Interstellar', 'Uma equipe viaja através de um buraco de minhoca no espaço.', 2014, 'Ficção Científica', 'filme', 169, 0),
('O Poderoso Chefão', 'A saga da família Corleone, máfia americana.', 1972, 'Drama', 'filme', 175, 0);

INSERT INTO video (titulo, descricao, ano, genero, tipo, num_temporadas, num_episodios, total_curtidas) VALUES
('Breaking Bad', 'Professor de química se torna fabricante de metanfetamina.', 2008, 'Drama', 'serie', 5, 62, 0),
('Stranger Things', 'Garoto desaparece e cidade descobre experimentos secretos.', 2016, 'Ficção Científica', 'serie', 4, 34, 0),
('The Office', 'Mockumentary sobre funcionários de escritório.', 2005, 'Comédia', 'serie', 9, 201, 0);
