# Agenda Telefonica - CRUD em Java (MySQL + Maven)

Aplicacao de console em Java que gerencia contatos (nome, telefone, e-mail)
com as quatro operacoes do CRUD persistindo os dados em um banco MySQL.

## Estrutura do projeto

```
agenda-telefonica/
├── pom.xml                         # configuracao Maven + dependencia MySQL
├── Dockerfile                      # imagem Docker da aplicacao Java
├── docker-compose.yml              # orquestra MySQL + app juntos
├── agenda_telefonica.sql           # dump do banco ja populado
└── src/main/java/com/agenda/
    ├── model/Contato.java          # classe Contato (nome, telefone, email)
    ├── util/ConexaoBanco.java      # conexao JDBC com o MySQL
    ├── dao/ContatoDAO.java         # operacoes SQL do CRUD
    └── app/
        ├── AgendaTelefonica.java   # gerenciamento (metodos do enunciado)
        └── AgendaTeste.java        # classe principal com o menu (main)
```

---

## Como rodar

So precisa do **Docker Desktop** instalado e aberto.

### 1. Subir o banco e rodar o programa

```bash
docker compose up -d mysql && docker compose run --rm app
```

O Docker vai:
1. Baixar e iniciar o MySQL com os 6 contatos de exemplo ja carregados
2. Compilar o projeto Java automaticamente
3. Abrir o menu da agenda no terminal

### 2. Usar o menu

```
1 - Adicionar um novo contato      (CREATE)
2 - Remover um contato existente   (DELETE)
3 - Buscar um contato pelo nome    (READ + opcao de UPDATE)
4 - Listar todos os contatos       (READ)
5 - Sair do programa
```

### 3. Parar quando terminar

```bash
docker compose down
```

---

## Mapeamento com o enunciado

- **Classe Contato** -> `model/Contato.java` (nome, telefone, email).
- **Classe AgendaTelefonica** -> `app/AgendaTelefonica.java` com os metodos
  `adicionarContato`, `removerContato`, `buscarContato` e `listarContatos`
  (alem de `atualizarContato` para cobrir o UPDATE).
- **Classe Principal AgendaTeste** -> `app/AgendaTeste.java` com o `main`
  e o menu de 1 a 5.
- **Tratamento de excecoes** -> entradas invalidas e contatos inexistentes
  lancam excecoes tratadas na interface; erros de banco sao capturados como
  `SQLException` sem derrubar o programa.

---

## Exportar o entregavel

```bash
zip -r agenda-telefonica.zip agenda-telefonica
```
