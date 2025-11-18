# ProjetoDeCepUfbra

Aplicativo Android desenvolvido no Android Studio usando Java para consulta e validação de CEP e UF. O projeto contém utilitários e telas de exemplo para pesquisar, validar e formatar endereços (CEP/UF).

## Status

- Plataforma: Android (Android Studio)
- Linguagem: Java
- Build: Gradle
- Versão mínima do Java: 11 (compatibilidade com toolchain Android conforme configuração do projeto)

## Pré-requisitos

- Android Studio
- Java 11 (ou conforme configuração do projeto)
- Gradle (wrapper incluído)

## Abrir o projeto

1. Clone o repositório:

   git clone https://github.com/Jeff0k11/ProjetoDeCepUfbra.git
   cd ProjetoDeCepUfbra

2. Abra o Android Studio e selecione "Open an existing Android Studio project" apontando para a pasta clonada.

## Como compilar e executar

- Usando o Gradle wrapper (recomendado):

    ./gradlew assembleDebug
    ./gradlew installDebug   # instala no dispositivo/emulador conectado

- Pelo Android Studio: clique em Run (▶) para executar no emulador ou dispositivo.

Observação: ajuste minSdkVersion e targetSdkVersion no arquivo app/build.gradle conforme necessário. Valores sugeridos:
- minSdkVersion: 21 (Android 5.0)
- targetSdkVersion: 33

## Testes

- Testes unitários (JVM):

    ./gradlew test

- Testes instrumentados (emulador/dispositivo):

    ./gradlew connectedAndroidTest

## Uso

Este repositório contém exemplos de Activity/Fragment e classes utilitárias para:
- Validar formato de CEP
- Buscar informações de endereço dada uma entrada de CEP
- Mapear e validar UF (unidade federativa)

Inclua exemplos de código ou descrições de classes específicas conforme necessário no README.

## Dependências

Verifique os arquivos build.gradle (nível de projeto e app) para a lista de dependências utilizadas. Atualize conforme necessário.

## Contribuição

Contribuições são bem-vindas. Abra issues para reportar bugs ou solicitar melhorias e envie pull requests com mudanças claras e testes quando aplicável.

## Licença

Distribuído sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

## Autor

Jeff0k11
