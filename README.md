# Campo Minado - Java Puro 💣

Decidi subir esse projeto para deixar registrado o desenvolvimento da lógica de um clássico Campo Minado feito totalmente em Java. O foco aqui foi blindar as regras de negócio e a estrutura do jogo antes de colocar qualquer interface visual. Atualmente, ele roda direto pelo console.

## 🧠 O que foi trabalhado no código:
- **Lógica e Estrutura (POO):** Divisão clara de responsabilidades entre o motor do jogo (Tabuleiro), os espaços (Campo) e a exibição (Visão).
- **Recursos Avançados:** Uso de Lambdas e Streams (inclusive `parallelStream()` para otimizar as buscas no tabuleiro) e tratamento de erros customizado para controlar o fim do jogo quando o usuário clica em uma bomba.
- **Testes Automatizados:** Criei uma suíte de testes com JUnit 5 para garantir que as regras mais críticas (como a detecção de vizinhos e abertura de campos) funcionem sem quebrar.

## 🚀 Próximos passos
Como a base lógica do jogo e os testes estão 100% validados, a próxima meta é criar a interface gráfica usando Java Swing para transformar o jogo de texto em uma aplicação desktop de verdade, com botões e janelas.
