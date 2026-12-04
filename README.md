# Calculadora de IMC (Android + Kotlin)

Aplicativo mobile simples desenvolvido em **Kotlin** no **Android Studio** para cálculo de Índice de Massa Corporal (IMC), criado para trabalho acadêmico de Mobile Coding.

## Funcionalidades
- Entrada de **Peso** (em kg, aceitando ponto ou vírgula).
- Entrada de **Altura** (em metros, ex.: `1.75` — também converte automaticamente caso seja informado em cm, ex.: `175`).
- Botão **Calcular IMC** com validação básica de campos vazios ou valores inválidos.
- Exibição do valor do IMC formatado e da classificação correspondente.

## Estrutura principal
- `app/src/main/java/com/example/calculadoraimc/MainActivity.kt` — Lógica de leitura, validação, cálculo e classificação do IMC.
- `app/src/main/res/layout/activity_main.xml` — Layout da tela principal.
- `app/src/main/res/values/strings.xml` — Textos e mensagens do aplicativo.

## Como abrir no Android Studio
1. Extraia o arquivo ZIP ou clone o repositório.
2. Abra o **Android Studio** e selecione **Open** apontando para a pasta do projeto.
3. Aguarde a sincronização do Gradle e execute no emulador ou dispositivo físico.
