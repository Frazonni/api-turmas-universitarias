

Atividade 9 PrÃ¡tica API Rest.pdf
55 linhas

pdf

pode me ajudar com isso: Projeto: Implementação de uma API RESTful para o Gerenciamento de Turmas Universitárias Este projeto deve ser feito em dupla. Descrição: Desenvolva uma API RESTful para o controle e gerenciamento de turmas em uma universidade. A API deve incluir as seguintes entidades principais: • Estudante: Representa os dados dos alunos matriculados. • Turma: Representa as turmas disponíveis para os cursos. • Professor: Representa os professores responsáveis pelas turmas. • Curso: Representa os cursos oferecidos pela universidade. Estrutura do Projeto: • Camadas da Arquitetura: o Model: Define as classes de entidade que representam as tabelas do banco de dados, com relacionamentos adequados entre Estudante, Turma, Professor e Curso. o Repository: Camada de acesso a dados, responsável por realizar operações CRUD no banco de dados para cada entidade. o Service: Camada de lógica de negócio que implementa as regras e validações para manipulação dos dados. o Controller: Define os endpoints da API para que clientes possam interagir com as entidades. Funcionalidades: • Implemente operações CRUD (Create, Read, Update, Delete) para cada entidade. • Cada entidade deve possuir seu próprio endpoint para facilitar a separação de responsabilidades e a manutenibilidade da API. • Endpoints e métodos HTTP devem ser nomeados e utilizados de acordo com as boas práticas RESTful: o GET para recuperação de dados. o POST para criação de novos registros. o PUT para atualização de registros existentes. o DELETE para exclusão de registros. Exemplo de Endpoints: • /estudantes para gerenciar estudantes. • /turmas para gerenciar turmas. • /professores para gerenciar professores. • /cursos para gerenciar cursos. Script SQL de Carga de Dados: Inclua um script SQL para carregar dados de teste, com as seguintes entidades: • 10 estudantes cadastrados • 2 cursos • 2 turmas • 2 professores • Matrícula de 5 alunos em cada turma Documentação da API: • Utilize a biblioteca Swagger para documentar a API, especificando detalhadamente as operações, endpoints e parâmetros. Vídeo de Demonstração: • Grave um vídeo demonstrando as operações CRUD (Listar, Consultar por ID, Cadastrar, Atualizar e Excluir) aplicadas à entidade "Turmas". Repositório GitHub: • Crie um repositório público no GitHub para hospedar o projeto, incluindo toda a estrutura do código, documentação e o script SQL. Entrega no AVA: • Envie o link do vídeo e o link do repositório GitHub no ambiente virtual de aprendizagem (AVA) para avaliação.

Mostrar mais
Vou te ajudar a criar essa API RESTful para gerenciamento de turmas universitárias! Vou desenvolver uma estrutura completa usando Spring Boot (Java), que é ideal para esse tipo de projeto.

Vou criar os componentes principais do projeto:

Model - Estudante.java
Código 
Agora vou criar os Repositories:

Repositories - Todas as interfaces
Código 
Agora vou criar os Services:

Service - EstudanteService.java
Código 
Agora vou criar os Controllers:

Controller - EstudanteController.java
Código 
Vamos passo a passo, pois ire criar no vscode essa atividade, explique detalhadamente o que eu tenho que fazer, uma coisa por vez

Perfeito! Vamos começar do zero, passo a passo. Vou te guiar na criação completa do projeto.

PASSO 1: Criar o Projeto Spring Boot
Primeiro, vamos criar a estrutura base do projeto. Você tem duas opções:

Opção A - Usar Spring Initializr (Recomendado)
Abra seu navegador e acesse: https://start.spring.io/
Configure o projeto assim:
Project: Maven
Language: Java
Spring Boot: 3.2.0 (ou a versão mais recente estável)
Project Metadata:
Group: com.universidade
Artifact: api-turmas
Name: api-turmas
Package name: com.universidade.api
Packaging: Jar
Java: 17 (ou 21 se você tiver instalado)
Adicione as seguintes dependências (clique em "ADD DEPENDENCIES"):
Spring Web
Spring Data JPA
H2 Database (para testes) OU MySQL Driver (se preferir usar MySQL)
Lombok
Validation
SpringDoc OpenAPI (Swagger) - se não encontrar, vamos adicionar depois no pom.xml
Clique em GENERATE - isso vai baixar um arquivo ZIP
Extraia o ZIP em uma pasta de sua escolha
Abra o VS Code e vá em File > Open Folder e selecione a pasta extraída
Você conseguiu fazer esse primeiro passo? Me confirme para continuarmos para o Passo 2, onde vamos configurar o application.properties e adicionar as dependências que faltam.

Consegui

Ótimo! Agora vamos configurar o projeto.

PASSO 2: Configurar o arquivo application.properties
No VS Code, navegue até a pasta: src/main/resources/
Você vai encontrar um arquivo chamado application.properties
Abra esse arquivo e delete todo o conteúdo (se tiver algo)
Cole esta configuração (vamos usar H2 Database que é mais simples para começar):
properties
# Configuração do Servidor
server.port=8080

# Configuração do Banco de Dados H2 (em memória)
spring.datasource.url=jdbc:h2:mem:universidade
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# Configuração JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Console H2 (para visualizar o banco)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Configuração do Swagger
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
Salve o arquivo (Ctrl+S)
PASSO 3: Verificar/Adicionar dependências no pom.xml
Abra o arquivo pom.xml (está na raiz do projeto)
Procure a seção <dependencies>
Verifique se tem a dependência do Swagger. Procure por algo como springdoc. Se NÃO tiver, adicione esta dependência dentro da seção <dependencies>:
xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.2.0</version>
</dependency>
Salve o arquivo (Ctrl+S)
Atualize as dependências do Maven:
Clique com botão direito no arquivo pom.xml
Selecione "Maven" ou procure por uma opção de reload/update
Conseguiu fazer esses passos? O projeto compilou sem erros?

Me confirme para continuarmos para o Passo 3, onde vamos criar a estrutura de pastas.

Ao clicar em maven aparece das opções new module e show effective POM.     pode passar para o passo 3 e demais

Perfeito! Não precisa se preocupar com isso agora. Vamos direto para o próximo passo.

PASSO 3: Criar a estrutura de pastas
No VS Code, navegue até: src/main/java/com/universidade/api/
Dentro da pasta api, vamos criar 4 novas pastas. Clique com botão direito em api e selecione "New Folder":
model
repository
service
controller
Sua estrutura deve ficar assim:
src/main/java/com/universidade/api/
├── controller/
├── model/
├── repository/
├── service/
└── ApiTurmasApplication.java (já existe)
PASSO 4: Criar as classes Model (Entidades)
Agora vamos criar as 4 entidades. Vou passar uma por vez.

4.1 - Criar a classe Estudante
Clique com botão direito na pasta model
Selecione "New File"
Nomeie como: Estudante.java
Cole este código:
Estudante.java
Código 
Salve o arquivo (Ctrl+S)
Dica: Não se preocupe se aparecer alguns erros vermelhos agora (como na classe Turma), eles vão sumir quando criarmos todas as classes.

Me confirme quando tiver criado a classe Estudante.java para eu passar a próxima classe!

Já crie, pode continuar de uma vez só tudo que falta de todo o projeto. mostre tudo mesmo, sem faltar nada

Perfeito! Vou te passar TUDO que falta agora. Vamos lá!

PASSO 4.2 - Criar a classe Professor
Crie o arquivo: model/Professor.java

Professor.java
Código 
PASSO 4.3 - Criar a classe Curso
Crie o arquivo: model/Curso.java

Curso.java
Código 
PASSO 4.4 - Criar a classe Turma
Crie o arquivo: model/Turma.java

Turma.java
Código 
PASSO 5 - Criar os Repositories
5.1 - EstudanteRepository
Crie o arquivo: repository/EstudanteRepository.java

EstudanteRepository.java
Código 
5.2 - ProfessorRepository
Crie o arquivo: repository/ProfessorRepository.java

ProfessorRepository.java
Código 
5.3 - CursoRepository
Crie o arquivo: repository/CursoRepository.java

CursoRepository.java
Código 
5.4 - TurmaRepository
Crie o arquivo: repository/TurmaRepository.java

TurmaRepository.java
Código 
PASSO 6 - Criar os Services
6.1 - EstudanteService
Crie o arquivo: service/EstudanteService.java

EstudanteService.java
Código 
6.2 - ProfessorService
Crie o arquivo: service/ProfessorService.java

ProfessorService.java
Código 
6.3 - CursoService
Crie o arquivo: service/CursoService.java

CursoService.java
Código 
6.4 - TurmaService
Crie o arquivo: service/TurmaService.java

TurmaService.java
Código 
PASSO 7 - Criar os Controllers
7.1 - EstudanteController
Crie o arquivo: controller/EstudanteController.java

EstudanteController.java
Código 
7.2 - ProfessorController
Crie o arquivo: controller/ProfessorController.java

ProfessorController.java
Código 
7.3 - CursoController
Crie o arquivo: controller/CursoController.java

CursoController.java
Código 
7.4 - TurmaController
Crie o arquivo: controller/TurmaController.java

TurmaController.java
Código 
PASSO 8 - Script SQL de Carga de Dados
Crie o arquivo: src/main/resources/data.sql

data.sql
Código 
PASSO 9 - Configurar o Swagger
Crie o arquivo: config/SwaggerConfig.java (crie a pasta config dentro de api)

SwaggerConfig.java
Código 
PASSO 10 - Atualizar o application.properties
Adicione esta linha no final do arquivo application.properties:

properties
spring.sql.init.mode=always
PASSO 11 - README.md completo para o GitHub
Crie o arquivo: README.md (na raiz do projeto)

README.md
Documento 
PASSO 12 - .gitignore
Crie o arquivo .gitignore na raiz do projeto (se não existir):

.gitignore
Código 
PASSO 13 - Como testar a API com exemplos JSON
Crie o arquivo: exemplos-json.md (na raiz do projeto)

exemplos-json.md
Documento 
✅ RESUMO DO QUE VOCÊ TEM AGORA:
Estrutura de Pastas Criadas:
src/main/java/com/universidade/api/
├── config/
│   └── SwaggerConfig.java
├── controller/
│   ├── EstudanteController.java
│   ├── ProfessorController.java
│   ├── CursoController.java
│   └── TurmaController.java
├── model/
│   ├── Estudante.java
│   ├── Professor.java
│   ├── Curso.java
│   └── Turma.java
├── repository/
│   ├── EstudanteRepository.java
│   ├── ProfessorRepository.java
│   ├── CursoRepository.java
│   └── TurmaRepository.java
├── service/
│   ├── EstudanteService.java
│   ├── ProfessorService.java
│   ├── CursoService.java
│   └── TurmaService.java
└── ApiTurmasApplication.java

src/main/resources/
├── application.properties
└── data.sql

Raiz do projeto:
├── README.md
├── .gitignore
├── exemplos-json.md
└── pom.xml
🚀 PRÓXIMOS PASSOS PARA VOCÊ:
1. Executar o projeto:
bash
mvn spring-boot:run
```

### **2. Acessar o Swagger:**
```
http://localhost:8080/swagger-ui.html
3. Testar os endpoints:
Use o Swagger UI ou
Use Postman/Insomnia com os exemplos JSON fornecidos
4. Para o vídeo de demonstração:
Demonstre as 5 operações CRUD na entidade Turmas:

Listar todas as turmas (GET /api/turmas)
Consultar por ID (GET /api/turmas/1)
Cadastrar nova turma (POST /api/turmas)
Atualizar turma (PUT /api/turmas/1)
Excluir turma (DELETE /api/turmas/1)
5. Criar repositório no GitHub:
bash
git init
git add .
git commit -m "Implementação inicial da API de Turmas Universitárias"
git branch -M main
git remote add origin https://github.com/seu-usuario/api-turmas.git
git push -u origin main
ESTÁ TUDO PRONTO! 🎉

Você tem todos os arquivos necessários. Agora é só executar e testar! Alguma dúvida sobre algum arquivo específico?








-- Script de Carga de Dados para Testes

-- Inserir Cursos (2 cursos)
INSERT INTO cursos (nome, codigo, carga_horaria, descricao) VALUES
('Ciência da Computação', 'CC001', 3200, 'Curso de bacharelado em Ciência da Computação'),
('Engenharia de Software', 'ES001', 3000, 'Curso de bacharelado em Engenharia de Software');

-- Inserir Professores (2 professores)
INSERT INTO professores (nome, email, telefone, especialidade) VALUES
('Dr. Carlos Silva', 'carlos.silva@universidade.edu', '(92) 98765-4321', 'Banco de Dados'),
('Dra. Ana Santos', 'ana.santos@universidade.edu', '(92) 98765-1234', 'Programação Web');

-- Inserir Turmas (2 turmas)
INSERT INTO turmas (codigo, semestre, ano, curso_id, professor_id) VALUES
('CC001-2025-1', '1º Semestre', 2025, 1, 1),
('ES001-2025-1', '1º Semestre', 2025, 2, 2);

-- Inserir Estudantes (10 estudantes)
INSERT INTO estudantes (nome, email, matricula, telefone) VALUES
('João Pedro Santos', 'joao.santos@estudante.edu', '2025001', '(92) 99111-1111'),
('Maria Oliveira Costa', 'maria.costa@estudante.edu', '2025002', '(92) 99222-2222'),
('Lucas Ferreira Lima', 'lucas.lima@estudante.edu', '2025003', '(92) 99333-3333'),
('Ana Carolina Souza', 'ana.souza@estudante.edu', '2025004', '(92) 99444-4444'),
('Pedro Henrique Alves', 'pedro.alves@estudante.edu', '2025005', '(92) 99555-5555'),
('Juliana Martins Rocha', 'juliana.rocha@estudante.edu', '2025006', '(92) 99666-6666'),
('Gabriel Silva Ribeiro', 'gabriel.ribeiro@estudante.edu', '2025007', '(92) 99777-7777'),
('Beatriz Costa Mendes', 'beatriz.mendes@estudante.edu', '2025008', '(92) 99888-8888'),
('Rafael Santos Barbosa', 'rafael.barbosa@estudante.edu', '2025009', '(92) 99999-9999'),
('Camila Rodrigues Dias', 'camila.dias@estudante.edu', '2025010', '(92) 99000-0000');

-- Matricular 5 alunos na primeira turma (CC001-2025-1)
INSERT INTO turma_estudante (turma_id, estudante_id) VALUES
(1, 1),
(1, 2),
(1, 3),
(1, 4),
(1, 5);

-- Matricular 5 alunos na segunda turma (ES001-2025-1)
INSERT INTO turma_estudante (turma_id, estudante_id) VALUES
(2, 6),
(2, 7),
(2, 8),
(2, 9),
(2, 10);
