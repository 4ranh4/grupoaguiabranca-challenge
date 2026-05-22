# Grupo Águia Branca - Ecossistema de Inovação

Este projeto é a entrega da Sprint 1 do Challenge Grupo Águia Branca. A proposta é um aplicativo Android nativo para apoiar a gestão da inovação corporativa dentro do grupo, conectando colaboradores da operação, gestores e liderança em uma mesma jornada.

A ideia central do app é simples: transformar dores reais do dia a dia em ideias estruturadas, priorizar essas ideias com critérios claros, converter as melhores em projetos e dar visibilidade dos resultados para a liderança.

## Objetivo da Sprint 1

A Sprint 1 pede um aplicativo mobile nativo Android ou iOS: Neste projeto, a escolha foi Android com Kotlin.

O app contempla os três perfis solicitados:

- Operador: consulta orientações estratégicas, cadastra ideias ou problemas operacionais e acompanha suas próprias contribuições.
- Gestor: consulta estratégias, analisa ideias, aprova ou reprova propostas e converte ideias aprovadas em projetos.
- Liderança: gerencia estratégias, acompanha projetos e visualiza indicadores consolidados de inovação.

## Conceito do Produto

O aplicativo foi pensado como um ecossistema interno de inovação, não apenas como um formulário de cadastro de ideias.

O nome visual usado no app é INOVAGAB, mantendo a marca do Grupo Águia Branca em destaque. A identidade visual segue a paleta de cores do Grupo:

- Cor primária: `#ccd6d3`
- Cor secundária: `#013171`
- Cor de botões e destaques: `#005fc5`
- Textos e fundos auxiliares: preto e branco

## Tecnologias Utilizadas

### Kotlin

Linguagem principal do app Android.

### Jetpack Compose

Framework usado para construir a interface. O Compose permite criar telas declarativas, mais fáceis de reaproveitar e evoluir.

### Material 3

Base de componentes visuais usada junto com o Compose. O app não segue um visual Material puro; os componentes foram customizados para respeitar a identidade visual do projeto.

### Navigation Compose

Responsável pela navegação entre telas, como login, home de cada perfil, ideias, projetos, estratégias e trilha de reconhecimento.

### Firebase

O projeto já possui dependências de Firebase Authentication, Cloud Firestore e Firebase Storage configuradas no Gradle. A integração real ainda será conectada em uma próxima etapa, mas a arquitetura já considera esse caminho.

## Usuários de Demonstração

O login não mostra botões de cargo. O usuário precisa informar e-mail e senha.

Contas disponíveis:

```text
operador@grupoaguiabranca.com.br
senha: 123456
```

```text
gestor@grupoaguiabranca.com.br
senha: 123456
```

```text
lider@grupoaguiabranca.com.br
senha: 123456
```

Cada e-mail direciona para uma experiência diferente no app.

## Funcionalidades Desenvolvidas

### Login

Tela inicial com o logo oficial do Grupo Águia Branca, campos de e-mail e senha e validação dos três perfis de demonstração.

O login permite testar o app como operador, gestor ou liderança. Também há botão de sair nas telas principais para retornar ao login e entrar com outro usuário.

### Dashboard do Operador

O operador tem uma visão focada em contribuição individual.

Indicadores exibidos:

- ideias enviadas;
- ideias em análise;
- ideias aprovadas;
- média do Radar de Valor;
- divisão do colaborador.

A tela também apresenta ações rápidas para cadastrar uma nova ideia, consultar estratégias e acessar a trilha de reconhecimento.

Quando não existem ideias cadastradas, o app mostra um estado vazio com chamada para registrar a primeira ideia.

### Dashboard do Gestor

O gestor tem uma central de decisão.

Indicadores exibidos:

- ideias na fila;
- maior pontuação no Radar de Valor;
- ideias aprovadas;
- projetos criados.

Quando operadores enviam ideias, elas aparecem para curadoria. O gestor pode aprovar, reprovar ou transformar uma ideia aprovada em projeto.

### Dashboard da Liderança

A liderança tem uma visão executiva do portfólio.

Indicadores exibidos:

- ROI previsto;
- retorno estimado;
- redução de custos;
- ganho médio de produtividade;
- total de ideias no funil;
- projetos ativos.

Também existe uma área visual de curva de valor e listagem de projetos em destaque.

### Orientações Estratégicas

A tela de estratégias permite consultar os direcionamentos da empresa.

A liderança pode criar e remover orientações estratégicas. Operadores e gestores apenas consultam.

As estratégias servem para conectar as ideias ao direcionamento do negócio.

### Cadastro de Ideias

O operador pode cadastrar uma ideia ou dor operacional informando:

- título;
- problema observado;
- impacto esperado;
- categoria;
- estratégia vinculada;
- potencial de redução de custos;
- ganho de produtividade estimado;
- impacto estratégico;
- urgência;
- facilidade de implementação.

Esses dados alimentam o Radar de Valor.

### Radar de Valor

O Radar de Valor é a pontuação usada para apoiar a priorização das ideias.

A pontuação considera:

- impacto estratégico;
- urgência;
- facilidade de implementação;
- potencial financeiro;
- ganho de produtividade.

Essa pontuação ajuda o gestor a enxergar rapidamente quais ideias têm maior potencial de retorno.

### Banco de Ideias

Tela usada pelo gestor para avaliar ideias enviadas.

Ações disponíveis:

- aprovar ideia;
- reprovar ideia;
- converter ideia aprovada em projeto.

As ideias aparecem ordenadas pela pontuação do Radar de Valor.

### Projetos

A tela de projetos reúne as iniciativas criadas a partir de ideias aprovadas ou cadastradas manualmente pelo gestor.

Cada projeto apresenta:

- status;
- progresso;
- ideia de origem;
- investimento;
- retorno estimado.

O gestor pode atualizar o progresso dos projetos.

### Trilha de Reconhecimento

A tela de trilha explica a jornada de engajamento da inovação.

O programa "Imova-se" representa a entrada de novas ideias e oportunidades de melhoria. A jornada evolui para validação, projeto e impacto real.

A tela também prepara o espaço para badges e reconhecimentos futuros.

## Organização do Projeto

Estrutura principal:

```text
GrupoAguiaBrancaInovacao/
├── app/
├── gradle/
├── img/
├── README.md
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

### app/

Módulo Android principal. Contém configurações Gradle, manifesto, recursos visuais e código Kotlin.

### img/

Pasta com os logos originais adicionados ao projeto.

### gradle/

Contém o catálogo de versões das dependências usadas no projeto.

## Organização do Código Kotlin

Package principal:

```text
br.com.grupoaguiabranca.inovacao
```

### MainActivity.kt

Activity principal do app. Ela carrega o conteúdo Compose.

### GrupoAguiaBrancaApp.kt

Aplica o tema visual do app e chama a navegação principal.

### ui/navigation

Contém as rotas e o `AppNavHost`, responsável por controlar a navegação entre as telas.

O `AppNavHost` também mantém, por enquanto, o estado em memória de:

- estratégias;
- ideias;
- projetos;
- usuário logado.

Essa estrutura será substituída por repositórios conectados ao Firebase na próxima etapa.

### ui/auth

Contém a tela de login.

### ui/home

Contém os dashboards principais:

- `OperatorHomeScreen.kt`
- `ManagerHomeScreen.kt`
- `LeaderHomeScreen.kt`

Cada dashboard foi criado para mostrar as informações mais relevantes para o cargo do usuário.

### ui/ideas

Contém:

- tela de cadastro de ideia;
- tela de revisão de ideias pelo gestor.

### ui/projects

Contém a listagem de projetos e ações de atualização de progresso.

### ui/strategy

Contém a tela de estratégias corporativas.

### ui/dashboard

Contém o dashboard consolidado de resultados.

### ui/recognition

Contém a trilha de reconhecimento e engajamento.

### ui/components

Contém componentes reutilizáveis do visual moderno do app, como:

- `DashboardHero`;
- `MetricCard`;
- `ModernBottomBar`;
- `ModernTopBar`;
- `EmptyStateCard`;
- `IdeaPreviewCard`;
- `ProjectPreviewCard`;
- botões primários e secundários.

### ui/theme

Contém cores, tipografia e tema Material 3 customizado.

### domain/model

Contém os modelos usados pelo app:

- `User`;
- `Strategy`;
- `Idea`;
- `IdeaDraft`;
- `Project`;
- `Badge`;
- `DashboardSummary`;
- enums de status e perfis.

### core/utils

Contém funções de cálculo:

- `InnovationScoreCalculator`: calcula o Radar de Valor.
- `RoiCalculator`: calcula o ROI previsto dos projetos.

### data/repository

Contém dados de demonstração usados apenas para usuários de login. As listas de ideias, projetos e estratégias começam vazias no app.

## Estado Atual do Projeto

O projeto já tem:

- estrutura Android com Kotlin e Compose;
- telas principais da Sprint 1;
- identidade visual aplicada;
- logos reais adicionados;
- preview HTML responsiva;
- fluxo local de login por perfil;
- dashboards por cargo;
- fluxo de ideias, aprovação e projetos em memória.

Ainda falta:

- conectar Firebase Authentication;
- conectar Cloud Firestore;
- persistir ideias, estratégias e projetos em nuvem;
- gerar APK;
- testar em Android Studio ou via GitHub Actions;
- preparar documentação final em PDF ou PPT;
- gravar vídeo demonstrativo.

## Entregáveis da Sprint 1

Para a entrega final, o projeto deve gerar:

- APK Android;
- código-fonte compactado ou repositório GitHub;
- documentação técnica em PDF ou PPT;
- vídeo demonstrativo de até 5 minutos.