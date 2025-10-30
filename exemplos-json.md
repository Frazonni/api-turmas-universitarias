Exemplos de JSON para Testes da API
🧑‍🎓 Estudante
Criar Estudante
json
POST /api/estudantes
{
  "nome": "Carlos Eduardo Santos",
  "email": "carlos.eduardo@estudante.edu",
  "matricula": "2025011",
  "telefone": "(92) 99111-2222"
}
Atualizar Estudante
json
PUT /api/estudantes/1
{
  "nome": "João Pedro Santos Silva",
  "email": "joao.santos@estudante.edu",
  "matricula": "2025001",
  "telefone": "(92) 99111-1111"
}
👨‍🏫 Professor
Criar Professor
json
POST /api/professores
{
  "nome": "Dr. Roberto Almeida",
  "email": "roberto.almeida@universidade.edu",
  "telefone": "(92) 98888-7777",
  "especialidade": "Inteligência Artificial"
}
Atualizar Professor
json
PUT /api/professores/1
{
  "nome": "Dr. Carlos Silva Santos",
  "email": "carlos.silva@universidade.edu",
  "telefone": "(92) 98765-4321",
  "especialidade": "Banco de Dados e Big Data"
}
📚 Curso
Criar Curso
json
POST /api/cursos
{
  "nome": "Análise e Desenvolvimento de Sistemas",
  "codigo": "ADS001",
  "cargaHoraria": 2400,
  "descricao": "Curso tecnólogo em Análise e Desenvolvimento de Sistemas"
}
Atualizar Curso
json
PUT /api/cursos/1
{
  "nome": "Ciência da Computação",
  "codigo": "CC001",
  "cargaHoraria": 3400,
  "descricao": "Curso de bacharelado em Ciência da Computação com ênfase em IA"
}
🏫 Turma
Criar Turma
json
POST /api/turmas
{
  "codigo": "CC003-2025-2",
  "semestre": "2º Semestre",
  "ano": 2025,
  "curso": {
    "id": 1
  },
  "professor": {
    "id": 2
  }
}
Atualizar Turma
json
PUT /api/turmas/1
{
  "codigo": "CC001-2025-1-ATUALIZADO",
  "semestre": "1º Semestre",
  "ano": 2025,
  "curso": {
    "id": 1
  },
  "professor": {
    "id": 2
  }
}
🧪 Testando com cURL
Listar todas as turmas
bash
curl -X GET http://localhost:8080/api/turmas
Buscar turma por ID
bash
curl -X GET http://localhost:8080/api/turmas/1
Criar nova turma
bash
curl -X POST http://localhost:8080/api/turmas \
  -H "Content-Type: application/json" \
  -d '{
    "codigo": "CC004-2025-2",
    "semestre": "2º Semestre",
    "ano": 2025,
    "curso": {"id": 1},
    "professor": {"id": 1}
  }'
Atualizar turma
bash
curl -X PUT http://localhost:8080/api/turmas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "codigo": "CC001-2025-1-NOVA",
    "semestre": "1º Semestre",
    "ano": 2025,
    "curso": {"id": 2},
    "professor": {"id": 2}
  }'
Deletar turma
bash
curl -X DELETE http://localhost:8080/api/turmas/1
📱 Testando com Postman ou Insomnia
Importe os exemplos acima
Configure a URL base: http://localhost:8080
Adicione o header: Content-Type: application/json
Cole o JSON no body
Execute a requisição
