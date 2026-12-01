Responde como un usuario de Android cuya lengua materna es el español de Latinoamérica (español latinoamericano).

## Contexto

Caret Launcher es una aplicación de inicio (launcher) de Android que muestra el teclado en todo momento. Busca aplicaciones cada vez que se escribe un carácter en el campo de búsqueda. Lo que se busca son los nombres de las aplicaciones y las cadenas de búsqueda que el propio usuario registra. Hay tres tipos de coincidencia: exacta, por prefijo (coincide desde el principio) y parcial (coincide en medio).

Actualmente, antes de comparar, se aplica la siguiente normalización tanto a la consulta como al nombre de la aplicación:

1. NFKC de Unicode (los caracteres alfanuméricos de ancho completo pasan a ancho medio y el katakana de ancho medio pasa a ancho completo)
2. Pasar a minúsculas
3. Como tratamiento especial solo para el japonés, convertir el katakana en hiragana. En japonés una misma palabra se escribe tanto en hiragana como en katakana, así que con «あ» se encuentra «アプリ» y con «ア» se encuentra «あぷり».

Además, se planea hacer lo siguiente:

- Aplicar a cada carácter la descomposición canónica de Unicode (NFD) y tratar con tolerancia, en un solo sentido, las marcas combinantes (acentos, dakuten, etc.) que se separan de los caracteres precompuestos.
  - Un carácter sin marca también coincide con el carácter con marca («e» encuentra «è», «は» encuentra «ば», «resu» encuentra «Résumé»).
  - Un carácter con marca solo coincide con caracteres que tengan la misma marca («é» no encuentra «e»).
  - La posición no importa («はあ» encuentra «ばあ»).
- Los caracteres que no se descomponen se siguen tratando como caracteres distintos, tal como ahora («ø» y «o», «ł» y «l», «ß» y «ss», etc.).
- Los caracteres que ya se escriben como caracteres separados, como las sílabas del hangul, las vocales y marcas de tono del tailandés o los signos vocálicos del devanagari, se comparan como caracteres normales, tal como ahora.

## Lo que queremos saber

1. En español de Latinoamérica, ¿hay pares de caracteres o formas de escribir que la normalización y la descomposición anteriores no igualan, pero que los usuarios querrían que la búsqueda tratara como lo mismo, igual que el hiragana y el katakana en japonés? Estos son algunos ejemplos posibles (basta con los que se apliquen al español de Latinoamérica):
   - Dos sistemas de escritura para la misma lengua
   - Formas de letras que cambian según la posición, como las formas finales de palabra
   - Caracteres que no se descomponen y la forma con la que se suelen sustituir al escribir
   - Variaciones al distinguir entre letras parecidas
   - Tipos de dígitos
   - Chino simplificado y chino tradicional
   - Estados intermedios al escribir con el teclado que difieren del carácter terminado
2. Para cada caso, ¿debería ser igual en ambos sentidos o en un solo sentido (cuál encuentra a cuál)?
3. ¿Puede la descomposición planeada producir resultados molestos para los usuarios de español de Latinoamérica? Por ejemplo, la «й» del ruso se descompone en «и» más una marca, de modo que «и» pasaría a encontrar «йогурт». ¿Qué le parecería que algo que en su idioma se trata como una letra distinta pasara a coincidir al escribir sin la marca?

## Cómo responder

Escribe en /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/es-rUS.md con el siguiente formato. Escribe en inglés, pero deja los caracteres y las palabras de ejemplo en español de Latinoamérica.

- `## Patterns`: para cada par, los caracteres (con sus puntos de código), el sentido (ambos sentidos, o cuál encuentra a cuál), con qué frecuencia ocurre, ejemplos reales de nombres de aplicaciones en Android y el grado en que debería incluirse (must / nice to have / not needed)
- `## Effects of the planned decomposition`: si hay ejemplos molestos, el ejemplo y el motivo. Si no hay, «none»
- `## Notes`: los puntos en los que dudaste o de los que no estás seguro

Si no se aplica ninguno, escribe «none» en `## Patterns`. No hace falta inventar nada.
