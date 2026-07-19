# MasterLine — Sistema de Gestão de Painéis Elétricos de Linha

## Status do projeto
 (Etapas 1, 2,  3, 4 e 5 do Projeto Integrador concluídas)

## Tecnologias utilizadas
- Java (JDK 25)
- Swing (interface gráfica desktop)
- NetBeans IDE
- FlatLaf (tema visual dark)
- MySQL (banco de dados relacional)
- JDBC (conexão Java com o banco de dados)
- MySQL Workbench (modelagem e administração do banco)
- Git e GitHub (versionamento de código)

## Time de desenvolvedores
- Felippe R M Verderame

## Objetivo do software
O MasterLine é um sistema desktop desenvolvido para auxiliar tecnicamente no dimensionamento elétrico de painéis para refrigeração comercial e industrial (supermercados, frigoríficos, câmaras frias). O sistema automatiza cálculos de corrente elétrica, recomendação de disjuntores e distribuição de circuitos, a partir de dados de potência de equipamentos resfriados, congelados e casa de máquinas — substituindo cálculos manuais por um processo padronizado, rápido e auditável.

## Funcionalidades do sistema
- **Gestão de Clientes**: cadastro, edição, exclusão e pesquisa de clientes (lojas/estabelecimentos atendidos)
- **Cadastro de Painéis Elétricos**: formulário completo com dados de tensão, resfriados, congelados, casa de máquinas e tipo de controlador
- **Cálculo automático de dimensionamento elétrico**: corrente total, disjuntor geral recomendado, distribuição de circuitos, disjuntores C10 e IDRs
- **Consulta de Painéis**: listagem e filtro de painéis por cliente, visualização de detalhes, edição e exclusão
- **Geração de Relatórios**: visualização formatada de um painel específico com todos os dados técnicos calculados
- **Impressão**: impressão de painéis e relatórios diretamente do sistema
- **Dashboard**: painel inicial com indicadores de clientes e painéis cadastrados, com status de conexão ao banco de dados
- **Persistência em banco de dados MySQL**: todos os dados são armazenados de forma permanente, com integridade referencial entre Clientes, Painéis e Resultados
