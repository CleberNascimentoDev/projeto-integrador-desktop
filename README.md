<p align="center">
  <img src="DesktopApp/src/images/Logo.png" alt="Logo MAINRH" width="340">
</p>

# MAINRH — Módulo Desktop

Aplicação desktop para gestão de cargos, processos seletivos e recrutadores, desenvolvida em **Java Swing** com banco de dados **MySQL**. Integra o projeto educacional **MainRH**, voltado a auxiliar turmas de Recursos Humanos na transição de controles manuais em papel para fluxos digitais.

## Escopo do módulo

O ecossistema **MainRH** compartilha um banco de dados relacional unificado (**MySQL**, com 11 tabelas), distribuído entre três plataformas (**Desktop**, **Web** e **Mobile**). O **Módulo Desktop** atua exclusivamente como painel administrativo do RH, operando diretamente sobre **3 tabelas**:

- **`Usuario`**: autenticação de administradores (`ADM`) e cadastro de novos usuários (`ADM` e `RECRUTADOR`).
- **`Cargo`**: cadastro, consulta, detalhamento, edição e exclusão/inativação de cargos.
- **`Processo_seletivo`**: criação, pesquisa, edição, encerramento e vinculação de recrutadores responsáveis (`id_usuario_fk`).

> **Nota de arquitetura:** Gestão de candidaturas, envio de currículos em PDF, realização de provas com sorteio aleatório (`random`), visualização de notas consolidadas e lançamento de avaliações de entrevistas e dinâmicas pertencem aos módulos **Web** e **Mobile**.

## Funcionalidades

- Login com e-mail e senha restrito a usuários administradores (`ADM`).
- Cadastro de usuários administradores (`ADM`) e recrutadores (`RECRUTADOR`).
- Cadastro, consulta, edição, exclusão e visualização de detalhes de cargos.
- Cadastro, pesquisa, edição e exclusão de processos seletivos vinculados a cargos.
- Atribuição e remoção de recrutadores em processos seletivos.
- Janelas de ajuda contextuais e guia de atalhos nas telas do sistema.

## Acessibilidade

A navegação por teclado está ativa por padrão. As opções visuais ficam no botão **Acessibilidade**, disponível no login e no menu principal, com preferências persistidas localmente via `java.util.prefs.Preferences`.

| Recurso | Comportamento |
| --- | --- |
| Navegação por teclado | Use `Tab` e `Shift+Tab` para navegar, `Espaço` para acionar botões e as setas para percorrer tabelas. |
| Baixa visão | Amplia textos e controles, aumenta o contraste e ajusta o layout à área da tela sem acrescentar barras de rolagem à janela. |
| Alto contraste | Aplica tema escuro de alto contraste com foco destacado e logotipos dedicados ([especificação](DesktopApp/docs/alto-contraste.md)). |
| Daltonismo | Disponibiliza paletas adaptadas para **Protanopia**, **Deuteranopia** e **Tritanopia**, preservando textos, símbolos e logotipos dedicados ([especificação](DesktopApp/docs/daltonismo.md)). |

**Baixa visão** pode ser combinada com os demais modos; **Alto contraste** e **Daltonismo** são mutuamente exclusivos. As diretrizes de criação de telas constam em [formularios-netbeans.md](DesktopApp/docs/formularios-netbeans.md).

Atalhos do menu principal:

| Tecla | Ação |
| --- | --- |
| `F2` | Gerenciar cargos |
| `F3` | Abrir processos seletivos |
| `F4` | Vincular recrutadores |
| `F6` | Cadastrar usuário |
| `F7` | Sobre o sistema |
| `F8` | Guia de atalhos |
| `Esc` | Sair do sistema |

## Tecnologias e requisitos

- **JDK 17 ou superior**: o projeto configura o código-fonte e o destino da compilação para Java 17.
- **Java Swing** para a interface desktop.
- **Apache NetBeans** e **Apache Ant** para edição e compilação do projeto.
- **MySQL 8.0.13 ou superior**, compatível com os valores padrão por expressão usados no script SQL, conforme a [documentação do MySQL](https://dev.mysql.com/doc/refman/8.0/en/data-type-defaults.html).
- **MySQL Connector/J 9.2.0**, incluído em `DesktopApp/lib/`.
- **AbsoluteLayout**, biblioteca de layout distribuída com o NetBeans.

> **Estado atual da persistência:** nesta fase, o Desktop utiliza conexão direta via **JDBC** (`src/database/`) e hash `SHA2(?, 256)` em SQL para validação dos componentes e da modelagem de dados, antes da migração para o back-end em **PHP**.

## Como executar

### 1. Obter o projeto

```bash
git clone [https://github.com/CleberNascimentoDev/projeto-integrador-desktop.git](https://github.com/CleberNascimentoDev/projeto-integrador-desktop.git)
cd projeto-integrador-desktop
```

### 2. Preparar o banco de dados

Inicie o servidor MySQL e execute o script [mainrh.sql](DesktopApp/src/database/mainrh.sql) (por exemplo, pelo MySQL Workbench). O script cria o banco `mainrh` em `utf8mb4`, todas as tabelas com `ENGINE=InnoDB` e o usuário administrador inicial.

Configure a conexão em [ConexaoBanco.java](DesktopApp/src/database/ConexaoBanco.java), ajustando `URL`, `USER` e `PASSWORD` para o seu ambiente. Atualmente, o código aponta para `localhost:3306`, banco `mainrh`, com usuário e senha `root`.

### 3. Abrir e compilar no NetBeans

1. Abra a pasta **DesktopApp** como projeto Java no NetBeans.
2. Selecione um **JDK 17 ou superior** nas propriedades do projeto.
3. Confira as bibliotecas **MySQL Connector/J** e **AbsoluteLayout**.
4. Ajuste o caminho de `file.reference.AbsoluteLayout.jar` em [project.properties](DesktopApp/nbproject/project.properties) caso sua instalação do NetBeans esteja em outra pasta. Confira também a biblioteca `absolutelayout` nas propriedades do projeto.
5. Execute **Limpar e Construir** para gerar o aplicativo.
6. Execute o projeto. A classe principal é `views.TelaLogin`.

### 4. Acesso inicial (Seed `MASTER`)

O script SQL já insere uma conta administrativa padrão para testes:

- **E-mail:** `123`
- **Senha:** `123`
- **Perfil:** `ADM`

### 5. Executar o JAR

Após a compilação, na pasta `DesktopApp`:

```bash
java -jar dist/DesktopApp.jar
```

Mantenha a pasta `dist/lib` junto do JAR, pois ela contém as dependências da aplicação. O comando `java` deve utilizar o JDK configurado nos requisitos.

## Implementações futuras (Roadmap técnico)

1. **Migração do JDBC para Back-end em PHP (API REST):**
   - Substituir o acesso direto ao MySQL (`ConexaoBanco` e DAOs JDBC) pelo consumo de endpoints HTTP/JSON da **API em PHP**, centralizando regras de negócio, controle de acesso por perfil e integração em tempo real com Web e Mobile.
2. **Substituição do `SHA2` por `password_hash()`:**
   - Remover o uso de `SHA2(?, 256)` nas rotinas de login e cadastro, delegando a geração e verificação de senhas à **API PHP** com **`password_hash()`** (Bcrypt/Argon2) e **`password_verify()`**, garantindo segurança adequada e compatibilidade de login entre Desktop, Web e Mobile.
3. **Refatoração para Exclusão Lógica (Soft Delete — RdN 07):**
   - Filtrar listagens, buscas e autenticação por **`ativo = 1`**.
   - Substituir comandos `DELETE` físicos em `CargoDao` e `ProcessoSeletivoDao` por inativação lógica (`UPDATE ... SET ativo = 0`), evitando erros de integridade referencial (`SQL 1451`) quando houver vínculos de candidatos, provas ou pontuações.
4. **Desacoplamento de interface e tratamento de erros:**
   - Manter chamadas de interface (`JOptionPane`) exclusivamente na camada de visão (`src/views/`), removendo-as da camada de conexão/infraestrutura para propagar exceções de forma controlada e evitar `NullPointerException`.

## Estrutura do projeto

```text
DesktopApp/
├── docs/            # Documentação de acessibilidade e padrões de formulários NetBeans
├── src/
│   ├── classes/     # Modelos e componentes compartilhados de UI e acessibilidade
│   ├── database/    # Conexão JDBC, DAOs e script SQL (fase atual antes da API PHP)
│   ├── views/       # Telas Swing e formulários do NetBeans
│   ├── icons/       # Ícones da interface
│   └── images/      # Logos padrão e variantes de acessibilidade
├── test/classes/    # Verificações executáveis de acessibilidade e fluxos
├── lib/             # MySQL Connector/J
├── nbproject/       # Configuração do projeto NetBeans
└── build.xml        # Compilação com Ant
```

## Verificações de acessibilidade

Há quatro verificações executáveis principais:

- `BaixaVisaoTeste`: ampliação, contraste e restauração das telas.
- `DaltonismoTeste`: paleta alternativa, contraste, restauração e ativação pelo botão.
- `AcessibilidadeTeste`: uso combinado dos modos, ativação em ordens diferentes e restauração do estado original.
- `AjudaTeste`: visibilidade da interrogação e quebra de linhas da ajuda no tema Nimbus, incluindo baixa visão e modos combinados.

Os testes usam consultas simuladas, sem acessar o banco real. Precisam de um ambiente com suporte gráfico ao Swing, embora não abram janelas visíveis.

Depois de gerar o JAR, execute na pasta `DesktopApp`, com o JDK no `PATH`. Os comandos abaixo usam o separador de classpath do Windows:

```powershell
javac --release 17 -encoding UTF-8 -cp "dist/DesktopApp.jar;dist/lib/*" -d build/test/classes test/classes/BaixaVisaoTeste.java test/classes/DaltonismoTeste.java test/classes/AcessibilidadeTeste.java test/classes/AjudaTeste.java
java -cp "build/test/classes;dist/DesktopApp.jar;dist/lib/*" classes.BaixaVisaoTeste
java -cp "build/test/classes;dist/DesktopApp.jar;dist/lib/*" classes.DaltonismoTeste
java -cp "build/test/classes;dist/DesktopApp.jar;dist/lib/*" classes.AcessibilidadeTeste
java -cp "build/test/classes;dist/DesktopApp.jar;dist/lib/*" classes.AjudaTeste
```
java -cp "build/test/classes;dist/DesktopApp.jar;dist/lib/*" classes.AjudaTeste
```

Em Linux ou macOS, substitua `;` por `:` no classpath.
