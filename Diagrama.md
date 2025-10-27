## Diagrama de Classes (Conceitual)

```
┌─────────────────────────────────────────────────────────────────┐
│                    <<interface>>                                │
│                 RedeSocialAdapter                               │
├─────────────────────────────────────────────────────────────────┤
│ + publicar(conteudo: Conteudo): Publicacao                     │
│ + obterEstatisticas(id: String): Estatisticas                  │
│ + removerPublicacao(id: String): boolean                       │
│ + getNomePlataforma(): String                                  │
│ + isAutenticado(): boolean                                     │
└─────────────────────────────────────────────────────────────────┘
                            △
                            │
            ┌───────────────┼───────────────┐
            │               │               │
            │               │               │
┌───────────▼─────────┐ ┌──▼────────────┐ ┌▼──────────────┐
│  TwitterAdapter     │ │InstagramAdapter│ │LinkedInAdapter│
├─────────────────────┤ ├────────────────┤ ├───────────────┤
│ - twitterAPI        │ │ - instagramAPI │ │ - linkedInAPI │
├─────────────────────┤ ├────────────────┤ ├───────────────┤
│ Adapta API Twitter  │ │Adapta Instagram│ │Adapta LinkedIn│
│ para interface      │ │para interface  │ │para interface │
│ unificada           │ │unificada       │ │unificada      │
└─────────────────────┘ └────────────────┘ └───────────────┘
            │                   │                   │
            │                   │                   │
            ▼                   ▼                   ▼
┌─────────────────────┐ ┌────────────────┐ ┌───────────────┐
│    TwitterAPI       │ │  InstagramAPI  │ │  LinkedInAPI  │
├─────────────────────┤ ├────────────────┤ ├───────────────┤
│ <<Adaptee>>         │ │ <<Adaptee>>    │ │ <<Adaptee>>   │
│                     │ │                │ │               │
│ + postTweet()       │ │+ createPost()  │ │+ shareContent()│
│ + getTweetStats()   │ │+ getPostMetrics│ │+ getShareAnalyt│
│ + deleteTweet()     │ │+ removePost()  │ │+ deleteShare()│
└─────────────────────┘ └────────────────┘ └───────────────┘
```

## Fluxo de Execução

```
Cliente (Main)
    │
    ▼
┌──────────────────────────────┐
│ RedeSocialFactory            │  ← Factory Method Pattern
│ ─────────────────────────── │
│ + criarAdapter()             │
│ + criarMultiplosAdapters()   │
└──────────────────────────────┘
    │
    │ cria
    ▼
┌──────────────────────────────┐
│ Adapters                     │  ← Adapter Pattern
│ (Twitter, Instagram, etc.)   │
└──────────────────────────────┘
    │
    │ registra em
    ▼
┌──────────────────────────────┐
│ GerenciadorMidiaSocial       │  ← Strategy Pattern
│ ─────────────────────────── │
│ + publicarEm()               │
│ + publicarEmTodas()          │
│ + obterEstatisticas()        │
│ + gerarRelatorioDesempenho() │
└──────────────────────────────┘
    │
    │ usa
    ▼
┌──────────────────────────────┐
│ RedeSocialAdapter (interface)│
└──────────────────────────────┘
    │
    │ implementado por
    ▼
┌──────────────────────────────┐
│ Adapters Concretos           │
│ (convertem chamadas)         │
└──────────────────────────────┘
    │
    │ delegam para
    ▼
┌──────────────────────────────┐
│ APIs Específicas             │
│ (TwitterAPI, InstagramAPI...)│
└──────────────────────────────┘
```

## Fluxo de Dados

```
Conteúdo Genérico (cliente)
        ↓
    Adapter
        ↓
Conversão para formato específico
        ↓
API Específica (Adaptee)
        ↓
Resposta específica
        ↓
    Adapter
        ↓
Conversão para formato unificado
        ↓
Publicacao/Estatisticas (cliente)
```
