Responda como um usuário de Android cuja língua materna é o português do Brasil.

## Contexto

O Caret Launcher é um app de tela inicial para Android em que o teclado fica sempre visível. A cada caractere digitado no campo de busca, ele procura apps. Ele procura no nome do app e no texto de busca que o próprio usuário cadastrou. Há três tipos de correspondência: exata, por prefixo (começa com o texto digitado) e por trecho (o texto aparece no meio).

Hoje, antes de comparar, a consulta e o nome do app passam pela mesma normalização:

1. NFKC do Unicode (letras e números de largura total viram largura normal; katakana de meia largura vira largura total)
2. Conversão para minúsculas
3. Um tratamento especial só para o japonês: katakana vira hiragana. Em japonês, a mesma palavra pode ser escrita tanto em hiragana quanto em katakana, por isso "あ" encontra "アプリ" e "ア" encontra "あぷり".

Além disso, está planejado o seguinte:

- Aplicar a decomposição canônica do Unicode (NFD) a cada caractere e tratar de forma mais flexível, em um só sentido, os sinais combinantes (acentos, dakuten etc.) que se separam dos caracteres pré-compostos.
  - Um caractere sem sinal também encontra o caractere com sinal ("e" encontra "è", "は" encontra "ば", "resu" encontra "Résumé").
  - Um caractere com sinal só encontra caracteres com o mesmo sinal ("é" não encontra "e").
  - A posição não importa ("はあ" encontra "ばあ").
- Caracteres que não se decompõem continuam sendo caracteres distintos, como hoje ("ø" e "o", "ł" e "l", "ß" e "ss" etc.).
- Caracteres que já são digitados como letras separadas, como as sílabas do hangul, as vogais e os sinais de tom do tailandês e os sinais de vogal do devanágari, continuam sendo comparados como caracteres comuns, como hoje.

## O que queremos saber

1. Em português do Brasil, existem pares de caracteres ou formas de escrever que a normalização e a decomposição acima não tornam iguais, mas que os usuários gostariam que a busca tratasse como a mesma coisa, como acontece com hiragana e katakana no japonês? Alguns exemplos possíveis (basta citar os que se aplicam ao português do Brasil):
   - dois sistemas de escrita para a mesma língua
   - formas de letra que mudam conforme a posição, como a forma final de uma palavra
   - caracteres que não se decompõem e a grafia que costuma ser digitada no lugar deles
   - variações na escolha entre letras parecidas
   - tipos de algarismos
   - chinês simplificado e tradicional
   - estados intermediários da digitação no teclado que diferem do caractere finalizado
2. Para cada caso, a equivalência deve valer nos dois sentidos ou em um só (de qual para qual)?
3. A decomposição planejada pode causar resultados incômodos para os usuários de português do Brasil? Por exemplo, o "й" do russo se decompõe em "и" mais um sinal, então "и" passa a encontrar "йогурт". O que você acha de caracteres que, na sua língua, são tratados como letras distintas passarem a ser encontrados por uma digitação sem o sinal?

## Como responder

Escreva em /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/pt.md no formato abaixo. Escreva em inglês, mas mantenha os caracteres e palavras dos exemplos em português do Brasil.

- `## Patterns`: para cada par, o caractere (com o ponto de código também), o sentido (nos dois sentidos, ou de qual para qual), a frequência com que ocorre, exemplos reais de nomes de apps no Android, e o grau em que deve ser incluído (must / nice to have / not needed)
- `## Effects of the planned decomposition`: se houver exemplos incômodos, o exemplo e o motivo; se não houver, "none"
- `## Notes`: pontos em que você ficou em dúvida ou sobre os quais não tem certeza

Se nada se aplicar, escreva "none" em `## Patterns`. Não é preciso forçar nada.
