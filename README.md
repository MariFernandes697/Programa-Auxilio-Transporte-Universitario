# Programa-Auxilio-Transporte-Universitario

# Sistema de Auxílio-Transporte Universitário — Curiúva/PR

Sistema web desenvolvido para digitalizar, centralizar e otimizar a gestão do **Programa Auxílio-Transporte Universitário** da **Secretaria Municipal de Educação de Curiúva (PR)**.

A plataforma substitui o fluxo manual baseado em formulários impressos e planilhas isoladas por um processo digital integrado, abrangendo desde a solicitação e o envio de documentos pelos estudantes até a análise pela Secretaria e o cálculo do repasse financeiro para a Prefeitura.

---

## Principais Funcionalidades

O sistema contempla **25 requisitos funcionais (RF01 a RF25)** divididos entre o portal do estudante e o painel administrativo da Secretaria:

- **Cadastro e Autenticação (RF01–RF02):** Criação e manutenção do perfil do estudante e controle de acesso para estudantes e servidores municipais.
- **Solicitação e Envio Digital de Documentos (RF03–RF08):** Abertura de primeira solicitação e renovação semestral, checklist orientativo, upload digital de comprovantes (residência, renda, matrícula/frequência e transporte/locação).
- **Análise e Gestão de Pendências (RF09–RF14):** Triagem de pedidos pelos servidores, classificação documental, registro de pendências com reenvio pelo estudante e deferimento/indeferimento com justificativa obrigatória.
- **Acompanhamento, Cálculo e Relatórios (RF15–RF25):** Controle de situação acadêmica e frequência presencial, notificações de status, cálculo do valor do auxílio conforme dias presenciais.

---

## Tecnologias Utilizadas

- **Banco de Dados:** PostgreSQL
- **Prototipação & Gestão:** Figma, Trello, Git & GitHub

---

## Estrutura do Repositório

```text
Programa-Auxilio-Transporte-Universitario/
├── backend/                        # API e regras de negócio em Java / Spring Boot
├── frontend/                       # Interfaces web (fluxos de estudante e servidor)
├── documentação/                   # Levantamento de requisitos, diagramas e atas
├── programaAuxilioUniversitario.sql # Script de estrutura (dump) do banco PostgreSQL
└── README.md
