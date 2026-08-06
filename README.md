# 🏢 Sistema de Gestão Empresarial

## 📖 Sobre o projeto

O Sistema de Gestão Empresarial é uma aplicação desktop desenvolvida em Java, com integração ao MySQL, voltado para o gerenciamento de funcionários, clientes e documentos corporativos. A aplicação permite realizar operações completas de cadastro, consulta, edição e exclusão de registros, além de gerar relatórios estatísticos com informações como médias, quantidades e valores máximos e mínimos relacionados aos dados cadastrados. O projeto foi desenvolvido com foco na aplicação prática de Programação Orientada a Objetos, arquitetura em camadas, padrão DAO e persistência de dados com JDBC, proporcionando experiência no desenvolvimento de aplicações desktop e na organização de sistemas de gestão.

## ✨ Funcionalidades

### Gestão de Funcionários
- Cadastro de funcionários;
- Edição de informações;
- Exclusão de registros;
- Listagem completa;
- Busca por nome ou cargo;
- Controle de salários;
- Diferentes tipos de cargos (Funcionário comum, Gerente e Horista).

### Gestão de Clientes
- Cadastro de clientes;
- Edição e Exclusão de dados;
- Consulta e busca;
- Informações de: CNPJ, Endereço, Ramo de atuação, Volume de vendas/negócios.

### Gerenciamento de Documentos
- Cadastro de documentos;
- Associação de documentos a funcionários;
- Edição e Exclusão;
- Consulta por funcionário.

### Estatísticas e Relatórios

O sistema calcula automaticamente:

- Funcionários: quantidade total e por cargo, média salarial, maior e menor salário.
- Clientes: quantidades, médias, valores máximos e mínimos relacionados aos negócios dos clientes.

## 🏛️ Arquitetura

O projeto foi estruturado utilizando:

- Programação Orientada a Objetos
- Arquitetura em camadas
- DAO (Data Access Object)
- JDBC para persistência
- Modelagem relacional de banco de dados

## 🛠️ Tecnologias

- Java
- MySQL

## 📸 Imagens

### Telas Iniciais Funcionário e Cliente

<p align="center">
  <img src="imagens/tela-principal-funcionario.png" width="700">
  <img src="imagens/tela-principal-cliente.png" width="700">
</p>

### Busca

<p align="center">
  <img src="imagens/busca.png" width="700">
</p>

### Telas Edição Funcionário e Cliente

<p align="center">
  <img src="imagens/edição-funcionario.png" width="700">
  <img src="imagens/edição-cliente.png" width="700">
</p>

### Tela Edição/Novo Documento
Aparece a partir do botão novo ou editar na tela de edição do funcionário

<p align="center">
  <img src="imagens/edição-documento.png" width="700">
</p>

### Telas Estatísticas Funcionário e Cliente

<p align="center">
  <img src="imagens/estatística-funcionario.png" width="700">
  <img src="imagens/estatística-cliente.png" width="700">
</p>

## 🎯 Aprendizados

- Integração com MySQL
- Conexão via JDBC
- Padrão DAO
- Operações CRUD completas
- Programação Orientada a Objetos
- Java Swing
- Interfaces gráficas
- Manipulação de tabelas

## 🚀 Como Executar

### 1. Clonar o Repositório
```bash
git clone https://github.com/Ingryd-Salinas/sistema-gestao-empresarial.git
cd sistema-gestao-empresarial
```
### 2. Configurar o Banco de Dados
1. Abra o **MySQL Workbench**.
2. Execute o arquivo `BancoDeDados.sql` (localizado na pasta `src/`) para criar a estrutura do banco.
3. Certifique-se de que o banco `gestao_empresarial` foi criado com sucesso.

⚠️ **Atenção:** Lembre-se de ajustar as credenciais de acesso ao banco (`user` e `password`) nos arquivos de código Python e Java para que correspondam à sua configuração local do MySQL.

### 3. Executar a aplicação

1. Abra a IDE **NetBeans**.
2. Vá em `File > Open Project` e selecione a pasta `GestaoEmpresarial`.
3. Se a IDE solicitar o driver do MySQL (`mysql-connector-java`), aponte para o arquivo `.jar` que está localizado dentro da pasta do projeto.
4. Clique no botão **Run** (Executar).