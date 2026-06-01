# 🐾 Sistema de Veterinária - Java + MySQL

## Pré-requisitos

- Java JDK 11+
- MySQL Server 8.0+
- MySQL Connector/J (jdbc)

---

## 1. Configurar o Banco de Dados

Execute o script abaixo no MySQL Workbench ou terminal:

```sql
-- conteúdo do arquivo: database/veterinaria.sql
```

Ou execute diretamente:
```bash
mysql -u root -p < database/veterinaria.sql
```

---

## 2. Baixar o Driver JDBC

Baixe o **MySQL Connector/J** em:
https://dev.mysql.com/downloads/connector/j/

Coloque o arquivo `.jar` (ex: `mysql-connector-j-8.x.x.jar`) na pasta `lib/`.

---

## 3. Configurar a Conexão

Edite o arquivo `src/main/java/veterinaria/Conexao.java` e ajuste:

```java
private static final String URL      = "jdbc:mysql://localhost:3306/veterinaria";
private static final String USUARIO  = "root";      // seu usuário MySQL
private static final String SENHA    = "sua_senha"; // sua senha MySQL
```

---

## 4. Compilar e Executar

### No Linux/Mac:
```bash
# Compilar
javac -cp "lib/*" -d out src/main/java/veterinaria/*.java

# Executar
java -cp "out:lib/*" veterinaria.Main
```

### No Windows:
```cmd
javac -cp "lib/*" -d out src\main\java\veterinaria\*.java
java -cp "out;lib/*" veterinaria.Main
```

---

## 5. Funcionalidades

- ✅ **Cadastrar** animais com todos os dados clínicos
- ✅ **Listar** todos os animais cadastrados
- ✅ **Buscar** por ID ou nome
- ✅ **Alterar** qualquer informação do animal
- ✅ **Deletar** registro do banco de dados
- ✅ **Controle de enfermidade** e medicamento vinculado

---

## Estrutura do Projeto

```
veterinaria/
├── README.md
├── database/
│   └── veterinaria.sql       ← Script do banco
├── lib/
│   └── mysql-connector-j-*.jar  ← Driver JDBC (baixar)
└── src/main/java/veterinaria/
    ├── Main.java              ← Ponto de entrada + menu
    ├── Conexao.java           ← Configuração do MySQL
    ├── Animal.java            ← Modelo de dados
    └── AnimalDAO.java         ← Operações CRUD
```
