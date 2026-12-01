Responda como utilizador de Android cuja língua materna é português europeu (variante de Portugal).

## Contexto

O Caret Launcher é uma aplicação de ecrã principal para Android em que o teclado está sempre visível. Cada vez que se escreve um carácter na caixa de pesquisa, procura aplicações. O que procura são os nomes das aplicações e as cadeias de pesquisa que o próprio utilizador registou. Há três tipos de correspondência: exata, por prefixo (começa pelo início) e parcial (corresponde a meio).

Neste momento, antes de comparar, aplica-se à consulta e ao nome da aplicação a seguinte normalização:

1. NFKC do Unicode (carateres alfanuméricos de largura total passam a largura normal; katakana de meia largura passa a largura total)
2. Passagem para minúsculas
3. Um tratamento especial só para o japonês: converter katakana em hiragana. Em japonês, a mesma palavra escreve-se tanto em hiragana como em katakana; por isso, "あ" encontra "アプリ" e "ア" encontra "あぷり"

Além disso, está prevista a seguinte alteração:

- Aplicar a cada carácter a decomposição canónica do Unicode (NFD) e tratar de forma permissiva, mas só num sentido, os sinais combinantes (acentos, dakuten, etc.) que se separam dos carateres compostos.
  - Um carácter sem sinal também corresponde ao carácter com sinal ("e" encontra "è", "は" encontra "ば", "resu" encontra "Résumé")
  - Um carácter com sinal só corresponde a carateres com o mesmo sinal ("é" não encontra "e")
  - A posição é indiferente ("はあ" encontra "ばあ")
- Os carateres que não se decompõem continuam a ser carateres distintos, como até agora ("ø" e "o", "ł" e "l", "ß" e "ss", etc.).
- Os carateres que já se escrevem como carateres independentes, como as sílabas do hangul, as vogais e os sinais de tom do tailandês e os sinais vocálicos do devanágari, continuam a ser comparados como carateres normais, como até agora.

## O que queremos saber

1. Em português europeu (variante de Portugal), existem pares de carateres ou de formas de escrita que a normalização e a decomposição acima não tornam iguais, mas que os utilizadores gostariam que fossem tratados como iguais na pesquisa, como acontece com hiragana e katakana em japonês? Seguem-se exemplos possíveis (basta indicar os que se aplicam ao português europeu (variante de Portugal)).
   - Dois sistemas de escrita para a mesma língua
   - Formas de letras que mudam consoante a posição, como a forma final
   - Carateres que não se decompõem e a forma que as pessoas costumam escrever em sua substituição
   - Variações na distinção entre carateres semelhantes
   - Tipos de algarismos
   - Chinês simplificado e tradicional
   - Estados intermédios da escrita no teclado que diferem do carácter final
2. Para cada caso, a equivalência deve ser nos dois sentidos ou só num sentido (qual encontra qual)?
3. A decomposição prevista pode ter resultados incómodos para os utilizadores de português europeu (variante de Portugal)? Por exemplo, em russo "й" decompõe-se em "и" mais um sinal, pelo que "и" passaria a encontrar "йогурт". O que sentem os falantes quando algo que na sua língua é tratado como um carácter distinto passa a ser encontrado por uma entrada sem sinal?

## Como responder

Escreva a resposta em /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/pt-rPT.md, no formato seguinte. Escreva em inglês, mas mantenha os carateres e as palavras de exemplo em português europeu (variante de Portugal).

- `## Patterns`: para cada par, os carateres (com os pontos de código), o sentido (nos dois sentidos, ou qual encontra qual), a frequência com que acontece, exemplos reais de nomes de aplicações Android e o grau de necessidade (must / nice to have / not needed)
- `## Effects of the planned decomposition`: se houver exemplos incómodos, o exemplo e o motivo; se não, "none"
- `## Notes`: pontos em que teve dúvidas ou de que não tem certeza

Se nada se aplicar, escreva "none" em `## Patterns`. Não é preciso forçar nada.
