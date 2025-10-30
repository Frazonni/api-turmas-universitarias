API RESTful - Gerenciamento de Turmas Universitárias
📋 Descrição do Projeto
API RESTful desenvolvida para o controle e gerenciamento de turmas em uma universidade. O sistema permite gerenciar estudantes, professores, cursos e turmas, com operações CRUD completas para todas as entidades.

🚀 Tecnologias Utilizadas
Java 17+
Spring Boot 3.2.0
Spring Data JPA
H2 Database (banco de dados em memória)
Maven
Swagger/OpenAPI (documentação da API)
Bean Validation
🏗️ Arquitetura do Projeto
O projeto segue uma arquitetura em camadas:

src/main/java/com/universidade/api/
├── model/          # Entidades JPA
├── repository/     # Repositórios (acesso a dados)
├── service/        # Lógica de negócio
├── controller/     # Endpoints REST
└── config/         # Configurações (Swagger)
📦 Entidades do Sistema
1. Estudante
ID (gerado automaticamente)
Nome
Email (único)
Matrícula (única)
Telefone
2. Professor
ID (gerado automaticamente)
Nome
Email (único)
Telefone
Especialidade
3. Curso
ID (gerado automaticamente)
Nome
Código (único)
Carga Horária
Descrição
4. Turma
ID (gerado automaticamente)
Código (único)
Semestre
Ano
Curso (relacionamento)
Professor (relacionamento)
Estudantes (relacionamento N:N)
🔗 Relacionamentos
Curso ↔ Turma: Um curso pode ter várias turmas (1:N)
Professor ↔ Turma: Um professor pode lecionar várias turmas (1:N)
Estudante ↔ Turma: Estudantes podem estar matriculados em várias turmas e turmas podem ter vários estudantes (N:N)
🛠️ Como Executar o Projeto
Pré-requisitos
Java 17 ou superior instalado
Maven instalado
IDE de sua preferência (VS Code, IntelliJ, Eclipse)
Passos para execução
Clone o repositório
bash
git clone https://github.com/seu-usuario/api-turmas.git
cd api-turmas
Execute o projeto com Maven
bash
mvn spring-boot:run
A aplicação estará rodando em:
http://localhost:8080
📚 Documentação da API (Swagger)
Após iniciar a aplicação, acesse a documentação interativa:

http://localhost:8080/swagger-ui.html
🗄️ Console do Banco de Dados H2
Para visualizar os dados no banco H2:

http://localhost:8080/h2-console
Configurações de conexão:

JDBC URL: jdbc:h2:mem:universidade
Username: sa
Password: (deixar em branco)
📡 Endpoints da API
Estudantes (/api/estudantes)
Método	Endpoint	Descrição
GET	/api/estudantes	Lista todos os estudantes
GET	/api/estudantes/{id}	Busca estudante por ID
POST	/api/estudantes	Cria novo estudante
PUT	/api/estudantes/{id}	Atualiza estudante
DELETE	/api/estudantes/{id}	Deleta estudante
Professores (/api/professores)
Método	Endpoint	Descrição
GET	/api/professores	Lista todos os professores
GET	/api/professores/{id}	Busca professor por ID
POST	/api/professores	Cria novo professor
PUT	/api/professores/{id}	Atualiza professor
DELETE	/api/professores/{id}	Deleta professor
Cursos (/api/cursos)
Método	Endpoint	Descrição
GET	/api/cursos	Lista todos os cursos
GET	/api/cursos/{id}	Busca curso por ID
POST	/api/cursos	Cria novo curso
PUT	/api/cursos/{id}	Atualiza curso
DELETE	/api/cursos/{id}	Deleta curso
Turmas (/api/turmas)
Método	Endpoint	Descrição
GET	/api/turmas	Lista todas as turmas
GET	/api/turmas/{id}	Busca turma por ID
POST	/api/turmas	Cria nova turma
PUT	/api/turmas/{id}	Atualiza turma
DELETE	/api/turmas/{id}	Deleta turma
📝 Exemplos de Requisições
Criar um novo estudante (POST)
json
POST /api/estudantes
{
  "nome": "João Silva",
  "email": "joao.silva@estudante.edu",
  "matricula": "2025011",
  "telefone": "(92) 99123-4567"
}
Criar uma nova turma (POST)
json
POST /api/turmas
{
  "codigo": "CC002-2025-2",
  "semestre": "2º Semestre",
  "ano": 2025,
  "curso": {
    "id": 1
  },
  "professor": {
    "id": 1
  }
}
💾 Dados de Teste
O sistema é carregado automaticamente com dados de teste ao iniciar:

✅ 2 Cursos
✅ 2 Professores
✅ 2 Turmas
✅ 10 Estudantes
✅ 5 Estudantes matriculados em cada turma
🎥 Vídeo de Demonstração
[Link para o vídeo demonstrando as operações CRUD da entidade Turmas]

👥 Autores
[Seu Nome] - [Seu Email]
[Nome do Parceiro] - [Email do Parceiro]
📄 Licença
Este projeto foi desenvolvido para fins acadêmicos.

📞 Contato
Para dúvidas ou sugestões, entre em contato através do email: contato@universidade.edu

