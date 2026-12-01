Responde como unha persoa usuaria de Android que ten o galego como lingua materna.

## Contexto

Caret Launcher é unha aplicación de inicio para Android na que o teclado está sempre visible. Cada vez que se escribe un carácter no campo de busca, busca aplicacións. Busca polo nome da aplicación e polos textos de busca que a propia persoa usuaria rexistrou. Hai tres tipos de coincidencia: exacta, de prefixo (coincide desde o principio) e parcial (coincide no medio).

Agora, antes de comparar, aplícase a seguinte normalización tanto á consulta como ao nome da aplicación:

1. NFKC de Unicode (letras e cifras de ancho completo a ancho medio, katakana de ancho medio a ancho completo)
2. Pasar a minúsculas
3. Un tratamento especial só para o xaponés: converter o katakana en hiragana. En xaponés a mesma palabra escríbese tanto en hiragana como en katakana, así que con 「あ」 búscase 「アプリ」 e con 「ア」 búscase 「あぷり」.

Ademais, está previsto facer o seguinte:

- Aplicar a cada carácter a descomposición canónica de Unicode (NFD) e tratar con lenidade, nun só sentido, os signos combinantes (acentos, dakuten, etc.) que se separan dos caracteres precompostos.
  - Un carácter sen signo coincide tamén co carácter con signo (「e」 coincide con 「è」, 「は」 con 「ば」, 「resu」 con 「Résumé」).
  - Un carácter con signo só coincide cun carácter co mesmo signo (「é」 non coincide con 「e」).
  - A posición non importa (「はあ」 coincide con 「ばあ」).
- Os caracteres que non se descompoñen seguen sendo caracteres distintos, como agora (「ø」 e 「o」, 「ł」 e 「l」, 「ß」 e 「ss」, etc.).
- Os que xa se escriben como caracteres separados, como as sílabas do hangul, as vogais e os signos de ton do tailandés ou os signos vocálicos do devanágari, seguen comparándose como caracteres normais, como agora.

## O que queremos saber

1. En galego, existen pares de caracteres ou de formas de escribir que, como o hiragana e o katakana en xaponés, non se igualan coa normalización e a descomposición anteriores, pero que a persoa usuaria querería que se tratasen como o mesmo na busca? A seguir hai exemplos posibles (basta con que sexan os que se apliquen ao galego).
   - Dous sistemas de escritura para a mesma lingua
   - Formas de letras que cambian segundo a posición, como as formas de final de palabra
   - Caracteres que non se descompoñen e a forma con que se adoita escribir en lugar deles
   - Variacións ao distinguir letras parecidas
   - Tipos de cifras
   - Caracteres simplificados e tradicionais
   - Estados intermedios ao teclear que son distintos do carácter completo
2. Para cada un, debería ser igual nos dous sentidos ou só nun sentido (de cal a cal coincide)?
3. A descomposición prevista pode dar resultados incómodos para as persoas usuarias de galego? Por exemplo, en ruso 「й」 descomponse en 「и」 máis un signo, así que con 「и」 pasa a coincidir 「йогурт」. Que che parece que, sen escribir o signo, coincidan caracteres que na túa lingua se tratan como letras distintas?

## Como responder

Escribe a resposta en /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/gl.md co seguinte formato. Escribe en inglés e deixa os caracteres e as palabras de exemplo en galego.

- `## Patterns`: para cada par, os caracteres (tamén os puntos de código), o sentido (nos dous sentidos, ou de cal a cal), a frecuencia con que se dá, exemplos reais en Android, como nomes de aplicacións, e o grao en que debería incluírse (must / nice to have / not needed)
- `## Effects of the planned decomposition`: se hai exemplos incómodos, o exemplo e o motivo. Se non, «none»
- `## Notes`: os puntos nos que dubidaches ou dos que non estás seguro

Se non hai nada que se aplique, escribe «none» en `## Patterns`. Non fai falta forzar nada.
