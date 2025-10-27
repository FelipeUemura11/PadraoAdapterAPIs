# Sistema de Integração de APIs de Mídia Social com Padrão Adapter

## 📋 Objetivo
Implementar um sistema unificado de gerenciamento de redes sociais utilizando o **padrão Adapter**, demonstrando competência em design de software, tratamento de complexidades de integração e criação de arquiteturas flexíveis para APIs heterogêneas.


### 1. **Adapter Pattern**
- **Objetivo**: Unificar APIs heterogêneas sob uma interface comum
- **Implementação**: Cada adapter traduz a interface específica da plataforma para `RedeSocialAdapter`


### 2. **Factory Method Pattern**
- **Objetivo**: Criação dinâmica de adapters com configuração flexível
- **Implementação**: `RedeSocialFactory` cria adapters baseado em tipo e configuração

### 3. **Strategy Pattern**
- **Objetivo**: Troca dinâmica entre diferentes plataformas
- **Implementação**: `GerenciadorMidiaSocial` permite selecionar plataformas em tempo de execução


