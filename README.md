# FisioManager

## Status do Projeto
🚧 Em desenvolvimento

## Objetivo
Sistema desktop de gestão para fisioterapeuta autônoma, centralizando 
informações de pacientes, agendamentos, atendimentos e pagamentos que 
antes ficavam espalhados entre cadernos, aplicativos de mensagem e 
sistemas distintos.

## Tecnologias Utilizadas
- Java (NetBeans IDE)
- Java Swing (interface gráfica desktop)
- MySQL (banco de dados)
- JDBC (conexão Java com MySQL)
- Git / GitHub (versionamento)

## Time de Desenvolvedores
- Leonardo Medeiros Corbellini

## Funcionalidades
- Autenticação com níveis de acesso (Fisioterapeuta e Secretária)
- Cadastro e consulta de pacientes
- Agendamento de sessões
- Registro de atendimentos e evolução clínica
- Controle de pagamentos
- Cadastro de serviços oferecidos
- Cadastro de residências e clínicas atendidas
- Dashboard com agendamentos do dia na tela principal

## Como Executar
- Ter o MySQL instalado e o banco `fisiomanager` criado
- Ter o Java JDK instalado
- Abrir o projeto no NetBeans
- Adicionar o driver `mysql-connector-j` nas Libraries do projeto
- Executar a classe `FisioManager.java`

## Acesso ao Sistema
- Usuário: `admin`
- Senha: `1234`

## Estrutura do Projeto
- `src/fisioManager` — classe principal e conexão com banco
- `src/fisioManager/modelo` — classes de modelo (Paciente, Agendamento, etc.)
- `src/fisioManager/telas` — telas do sistema em Java Swing

## Banco de Dados
- SGBD: MySQL
- Nome do banco: `fisiomanager`
- Tabelas: usuarios, pacientes, residencias, agendamentos, 
  agendamentos_servicos, atendimentos, pagamentos, servicos

## Melhorias Futuras
- Adicionar backup automático a cada 12 horas
- Implementar relatórios de pagamentos por período
- Implementar controle de agendamentos duplicados no mesmo horário

