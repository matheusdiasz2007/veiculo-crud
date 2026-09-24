# Sistema de Cadastro de Veículos — CRUD em Java

Projeto didático que demonstra, passo a passo, a lógica de programação por trás de um
CRUD (Create, Read, Update, Delete) em Java com integração a banco de dados relacional (MySQL).

O código está dividido em **três frentes**, cada uma identificada por uma cor — a mesma
convenção usada na apresentação em slides que acompanha este repositório:

| Cor | Tópico | Onde está |
|---|---|---|
| 🔵 Azul | Criação das variáveis | `src/main/java/model/Veiculo.java` |
| 🟢 Verde | Integração com o banco de dados | `src/main/java/dao/ConnectionFactory.java` e `VeiculoDAO.java` |
| 🟠 Laranja | Regras de negócio (If / Else) | `src/main/java/service/VeiculoService.java` |

---

## 🗂️ Estrutura do repositório

```
veiculo-crud/
├── pom.xml
├── README.md
├── .gitignore
├── sql/
│   └── schema.sql              -- cria o banco e a tabela "veiculo"
└── src/main/java/
    ├── Main.java                -- ponto de entrada (menu no console)
    ├── model/
    │   └── Veiculo.java          -- 🔵 ETAPA 1: variáveis
    ├── dao/
    │   ├── ConnectionFactory.java-- 🟢 ETAPA 2: abre a conexão JDBC
    │   └── VeiculoDAO.java       -- 🟢 ETAPA 2: comandos SQL (CRUD)
    └── service/
        └── VeiculoService.java   -- 🟠 ETAPA 3: regras de negócio (If/Else)
```

---

## 🔵 Etapa 1 — Criação das variáveis

Em `model/Veiculo.java` cada atributo (`placa`, `marca`, `modelo`, `ano`, `cor`, `ativo`)
é uma variável de instância que representa uma informação real do veículo. É o "molde"
que as outras camadas do sistema usam para trafegar dados.

Lógica de programação:
1. Declarar o tipo e o nome de cada variável (`private String placa;`).
2. Criar construtores para inicializar essas variáveis em diferentes cenários (cadastro novo x reconstrução vinda do banco).
3. Criar `getters`/`setters` para acessar e alterar as variáveis de forma controlada.

## 🟢 Etapa 2 — Integração com o banco de dados

1. `ConnectionFactory` concentra a URL, usuário e senha, e abre a conexão JDBC (`DriverManager.getConnection`).
2. `VeiculoDAO` recebe essa conexão e executa comandos SQL parametrizados (`PreparedStatement`) para:
   - `INSERT` (Create)
   - `SELECT` (Read — todos, por id, por placa)
   - `UPDATE` (Update)
   - `DELETE` (Delete)
3. Cada linha retornada do banco (`ResultSet`) é convertida de volta em um objeto `Veiculo` pelo método auxiliar `montarVeiculo`.

## 🟠 Etapa 3 — Regras de negócio (If / Else)

`VeiculoService` é a camada que decide **se** uma operação pode acontecer, usando
estruturas `if / else if / else` antes de chamar o DAO. Exemplos implementados:

- Cadastro: placa obrigatória → ano dentro de uma faixa válida → placa não pode estar duplicada → senão, salva.
- Atualização: veículo precisa existir → não pode estar inativo → ano precisa ser válido → senão, atualiza.
- Remoção: veículo precisa existir → não pode já estar inativo → senão, faz exclusão lógica (`ativo = false`).

## Etapa 4 — Fluxo completo

`Main.java` exibe um menu no console e delega cada opção para `VeiculoService`, que por
sua vez aciona `VeiculoDAO`:

```
Main (menu)  →  VeiculoService (🟠 valida)  →  VeiculoDAO (🟢 executa SQL)  →  Banco de dados
```

---

## ▶️ Como executar

1. Crie o banco e a tabela executando `sql/schema.sql` no MySQL.
2. Ajuste usuário/senha em `ConnectionFactory.java`.
3. Compile e rode com Maven:
   ```bash
   mvn compile
   mvn exec:java -Dexec.mainClass="Main"
   ```
   (ou importe o projeto em sua IDE preferida e rode `Main.java` diretamente).

---

## 📊 Apresentação

A apresentação em PowerPoint que acompanha este repositório (`Sistema_Cadastro_Veiculos_CRUD.pptx`)
detalha cada uma das etapas acima, slide a slide, com os mesmos códigos de cor.
