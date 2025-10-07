# 🚀 AESO Source - Sistema de Gestão de RH

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ%20IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)
![Scrum](https://img.shields.io/badge/Scrum-009688?style=for-the-badge&logo=trello&logoColor=white)
![Railway](https://img.shields.io/badge/Railway-0B0D0E?style=for-the-badge&logo=railway&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)
![Figma](https://img.shields.io/badge/Figma-F24E1E?style=for-the-badge&logo=figma&logoColor=white)

---

## 🧠 Sobre o Projeto

O **AESO Source** é um sistema de **Gestão de Recursos Humanos**, desenvolvido como parte de um desafio prático com tempo limitado de **16 horas**.  
Nosso objetivo foi **planejar, estruturar e implementar** uma solução completa, passando por todas as etapas de **levantamento de requisitos, modelagem e desenvolvimento**.

Devido ao tempo disponível, decidimos focar em um dos principais fluxos do sistema:  
💼 **Fluxo de Contratação**, que engloba o gerenciamento de **administradores, recrutadores e candidatos**.

---

## ⚙️ Tecnologias Utilizadas

| Categoria | Ferramentas |
|------------|-------------|
| 💻 **Backend** | Java, IntelliJ IDEA |
| 🗄️ **Banco de Dados** | MySQL |
| ☁️ **Hospedagem** | Railway |
| 🎨 **Prototipagem** | Figma |
| 🧩 **Controle de Versão** | GitHub |
| 📋 **Gestão Ágil (Scrum)** | GitHub Projects |

---

## 🧠 Planejamento e Metodologia

Durante o desenvolvimento, aplicamos práticas ágeis inspiradas no **Scrum**:

- 📅 **Sprints Curtas** para organização das tarefas via GitHub Projects  
- 🧭 **Reuniões de alinhamento** para priorização do fluxo de contratação  
- 📑 **Definição de papéis e responsabilidades** (Administrador, Recrutador e Candidato)  
- 🧩 **Divisão modular das camadas:** Controller, Service, Repository e View  

---

## 🧱 Arquitetura

O sistema foi desenvolvido com base em princípios de **organização em camadas**, garantindo separação de responsabilidades e facilidade de manutenção.
Abaixo está uma visão geral da estrutura do repositório:

```text
📦 aeso-source
├── 📂 src
│   ├── 📂 main
│   │   ├── 📂 java/com/aeso/source
│   │   │   ├── 📂 controller
│   │   │   ├── 📂 dto
│   │   │   ├── 📂 model
│   │   │   ├── 📂 repository
│   │   │   ├── 📂 service
│   │   │   └── 📂 view
│   │   └── 📂 resources
│   │       ├── application.properties
│   │       └── data.sql
└── 📄 pom.xml

```


📌 **Padrões de organização:**  
- `controller` → Fluxo de cada funcionalidade do sistema  
- `dto` → Estruturas de entrada e saída (Requests / Responses)  
- `infrastructure` → Conexão, autenticação e persistência (DAO / Repository)  
- `exception` → Tratamento de erros específicos  
- `view` → Interações em modo terminal

---

## 💡 Funcionalidades Implementadas

✅ Cadastro e autenticação de usuários  
✅ Gerenciamento de vagas e candidaturas  
✅ Visualização e atualização de informações  
✅ Fluxo completo de contratação (Administrador, Recrutador, Candidato)  
✅ Persistência de dados no banco MySQL  
✅ Integração com Railway para deploy rápido  

---  

## 🚀 Como Executar o Projeto

### 🔧 Pré-requisitos
- Java **22**
- Maven
- MySQL (configuração local)
- IDE (IntelliJ, Eclipse ou VS Code)

### ▶️ Execução
1. Clone o repositório:
   ```bash
   git clone https://github.com/Luca5Eckert/aeso-source.git
2. Configure o banco de dados no arquivo:
   ```bash
   src/main/resources/application.properties
3. Compile e execute o projeto diretamente na IDE ou via terminal:
   ```bash
   mvn compile
   java -cp target/classes com.aeso.source.AesoSourceApplication
4. O sistema será executado em modo terminal, sem interface gráfica.

-----

## 🎨 Design e Organização

**🔗 Figma (Protótipo de Telas):** [Adicionar link do protótipo quando finalizado]

**🧭 Planejamento Ágil:** Organização de tarefas via GitHub Projects (privado)

**🧠 Fluxos de Usuários:** Modelagem completa dos fluxos de Candidatos e Recrutadores no Figma
(Imagem de referência incluída na pasta de documentação do projeto)

-----

## 👥 Equipe AESO Source

### Integrante
**🧠 Luiz Guilherme**

**🎨 Heloisa**

**🧩 Lucas Eckert**

**⚙️ Igor Savero**

---

## 🧠 Aprendizados

### Durante o desenvolvimento, a equipe aprimorou habilidades em:

📅 Planejamento ágil e colaboração com GitHub Projects

🖥️ Integração entre Java e MySQL via JDBC

🧱 Estruturação modular e reutilizável de código

🧩 Modelagem de fluxos de usuário e prototipagem visual

---

## 💡 Próximos Passos

🎨 Finalizar o protótipo visual no Figma

🪟 Implementar interface gráfica (Swing ou Web)

🧑‍💼 Expandir o sistema para incluir o papel de Administrador

🧾 Adicionar logs e camadas de validação adicionais

---

## 📎 Links Importantes

**🔗 Repositório GitHub:** AESO Source

**🎨 Figma (board):** https://www.figma.com/board/8k3L6WuCXbgPIwu0I3VmgJ/Aeso-Source

**💻 Protótipo:** [Adicionar link quando disponível]

---

## 🏁 Conclusão

O projeto **AESO Source** demonstra nossa capacidade de **planejar, desenvolver e entregar soluções reais em prazos curtos**, aplicando **boas práticas de desenvolvimento, versionamento e trabalho em equipe**.  

Com mais tempo, poderíamos expandir o sistema para incluir **todos os módulos do RH**, como gestão de benefícios, treinamentos e avaliações de desempenho.  

> “Pequenos prazos não limitam boas ideias — apenas aceleram grandes soluções.” 💬

---

## 🧷 Badges Personalizadas

![Status](https://img.shields.io/badge/Status-Concluído-success?style=flat-square)
![Tempo de Desenvolvimento](https://img.shields.io/badge/Tempo-16h-blue?style=flat-square)
![Equipe](https://img.shields.io/badge/Equipe-5%20integrantes-purple?style=flat-square)
![Fluxo](https://img.shields.io/badge/Fluxo-Contratação-orange?style=flat-square)
