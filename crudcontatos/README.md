📌 TÍTULO DO PROJETO
CRUD de Contatos em Java (Console + MVC)

📖 Sobre o Projeto

Esse projeto é um CRUD de Contatos feito em Java, seguindo a estrutura MVC (Model–View–Controller) para
organizar o código.
Tudo roda direto no console, sem interface gráfica, e permite:

➕ Adicionar contatos

✏ Atualizar contatos

❌ Remover contatos

📋 Listar contatos

🔁 Menu interativo até o usuário escolher sair

Esse projeto é ideal pra quem está aprendendo Java e quer entender manipulação de listas, orientação a
objetos e o padrão MVC.

🧩 Tecnologias Utilizadas

Java (JDK 21, 22, 23, 24, 25… etc) → funciona em qualquer versão 17+

VS Code / IntelliJ / Eclipse (qualquer IDE roda tranquilo)

Nenhuma lib externa → só Java puro

⚙️ Requisitos para rodar

Antes de rodar o projeto, você precisa ter:

✔ Java JDK instalado

Verifique sua versão:

java -version

✔ Compilador Java funcionando
javac -version

✔ (Opcional) VS Code com a extensão Extension Pack for Java

Se estiver usando VS Code, instalar esse pacote deixa tudo mais fácil.

🚀 Como rodar o projeto
1️⃣ Clonar o repositório
git clone https://github.com/4l3xt0rres/CRUD-no-console-.git

2️⃣ Entrar na pasta
cd NOME_DO_REPOSITORIO

3️⃣ Compilar os arquivos

Se os arquivos estiverem dentro de um package, tipo crudcontatos, usa:

javac crudcontatos/*.java


Se não tiver package:

javac *.java

4️⃣ Executar

Se tiver package:

java crudcontatos.ContatosView


Se não tiver:

java ContatosView

🧱 Estrutura do Projeto
/crudcontatos
|-- Contatos.java          # Modelo (dados do contato)
|-- ContatosController.java # Lógica do CRUD
|-- ContatosView.java       # Interface via console/menu
|-- README.md

🧠 Funcionamento do CRUD
Adicionar

Usuário informa nome e número → salva e gera ID automático.

Atualizar

Usuário informa ID → altera nome ou número.

Remover

Usuário informa ID → contato some da lista.

Listar

Mostra todos os contatos cadastrados com ID, nome e número.

📸 Exemplo de Execução
===== MENU =====
1 - Adicionar
2 - Atualizar
3 - Remover
4 - Sair
Escolha:


Depois de cada ação:

--- Lista de Contatos ---
1 - Alex | 99999-9999
2 - Maria | 88888-8888

🛠 Possíveis Melhorias Futuras

Criar versão com interface gráfica (Swing)

Criar versão com banco de dados SQLite

Salvar contatos em arquivo .txt

Criar API REST com Spring Boot

Adicionar testes unitários

👤 Autor

Alexsandro Torres
💻 Estudante de Ciências da Computação
🚀 Evoluindo no Java e construindo projetos práticos