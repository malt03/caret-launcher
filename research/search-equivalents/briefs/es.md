Responde como un usuario de Android cuya lengua materna es el español de España (español peninsular).

## Contexto

Caret Launcher es una aplicación de inicio (launcher) para Android que siempre tiene el teclado visible. Busca aplicaciones cada vez que se escribe un carácter en el campo de búsqueda. Lo que se busca son los nombres de las aplicaciones y las cadenas de búsqueda que el propio usuario registra. Hay tres tipos de coincidencia: exacta, por prefijo (coincide desde el principio) y parcial (coincide en medio).

Actualmente, antes de comparar, se aplica la siguiente normalización tanto a la consulta como al nombre de la aplicación:

1. NFKC de Unicode (letras y cifras de ancho completo a ancho medio, katakana de ancho medio a ancho completo)
2. Pasar a minúsculas
3. Un tratamiento especial solo para el japonés: convertir el katakana en hiragana. En japonés, una misma palabra se escribe tanto en hiragana como en katakana, así que con «あ» se encuentra «アプリ» y con «ア» se encuentra «あぷり».

Además, se tiene previsto hacer lo siguiente:

- Aplicar a cada carácter la descomposición canónica de Unicode (NFD) y tratar con indulgencia, en una sola dirección, los signos combinables (acentos, dakuten, etc.) que se separan de los caracteres precompuestos.
  - Un carácter sin signo también coincide con el que tiene signo («e» coincide con «è», «は» con «ば», «resu» con «Résumé»).
  - Un carácter con signo solo coincide con caracteres que tengan el mismo signo («é» no coincide con «e»).
  - La posición no importa («はあ» coincide con «ばあ»).
- Los caracteres que no se descomponen siguen siendo caracteres distintos, como hasta ahora («ø» y «o», «ł» y «l», «ß» y «ss», etc.).
- Lo que ya se escribe como caracteres independientes, como las sílabas del hangul, las vocales y los signos de tono del tailandés o los signos vocálicos del devanagari, se sigue comparando como caracteres normales, como hasta ahora.

## Lo que queremos saber

1. En español de España, ¿hay pares de caracteres o de formas de escribir que, con la normalización y la descomposición anteriores, no resultan iguales, pero que el usuario querría que se tratasen como lo mismo en una búsqueda, igual que el hiragana y el katakana en japonés? Estos son ejemplos posibles (basta con los que se apliquen al español de España):
   - Dos sistemas de escritura que sirven para escribir la misma lengua
   - Formas de letras que cambian según la posición, como las formas finales
   - Caracteres que no se descomponen y la forma con la que se suele escribir en su lugar
   - Variaciones al distinguir letras parecidas
   - Tipos de cifras
   - Caracteres simplificados y tradicionales
   - Estados intermedios al escribir con el teclado que difieren del carácter terminado
2. Para cada uno, ¿debería ser igual en ambas direcciones o en una sola (cuál coincide con cuál)?
3. ¿Puede la descomposición prevista producir resultados molestos para los usuarios de español de España? Por ejemplo, la «й» rusa se descompone en «и» más un signo, de modo que «и» pasaría a coincidir con «йогурт». ¿Qué le parece que algo que en su lengua se trata como una letra distinta pase a coincidir al escribir sin el signo?

## Cómo responder

Escribe la respuesta en /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/es.md con el siguiente formato. Escribe en inglés, y deja los caracteres y palabras de ejemplo en español de España tal como son.

- `## Patterns`: para cada par, los caracteres (con sus puntos de código), la dirección (ambas, o de cuál a cuál), con qué frecuencia ocurre, ejemplos reales como nombres de aplicaciones que existen en Android, y el grado en que debería incluirse (must / nice to have / not needed)
- `## Effects of the planned decomposition`: si hay ejemplos molestos, el ejemplo y el motivo. Si no los hay, «none»
- `## Notes`: los puntos en los que dudaste o de los que no estás seguro

Si no hay nada que se aplique, escribe «none» en `## Patterns`. No hace falta inventar nada.
