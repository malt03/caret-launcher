Répondez en tant qu'utilisateur ou utilisatrice d'Android dont la langue maternelle est le français canadien (français du Canada).

## Contexte

Caret Launcher est une application d'accueil Android dont le clavier est toujours affiché. À chaque caractère saisi dans le champ de recherche, elle cherche des applications. La recherche porte sur le nom des applications et sur les chaînes de recherche que l'utilisateur enregistre lui-même. Il existe trois types de correspondance : exacte, par préfixe (le début concorde) et partielle (la concordance se trouve au milieu).

Actuellement, avant la comparaison, la requête et le nom de l'application subissent tous deux la normalisation suivante :

1. NFKC d'Unicode (les lettres et chiffres pleine chasse deviennent demi-chasse, les katakana demi-chasse deviennent pleine chasse)
2. Passage en minuscules
3. Traitement spécial réservé au japonais : conversion des katakana en hiragana. En japonais, un même mot peut s'écrire en hiragana comme en katakana; c'est pourquoi « あ » permet de trouver « アプリ », et « ア » de trouver « あぷり ».

On prévoit d'ajouter ce qui suit :

- Chaque caractère passe par la décomposition canonique d'Unicode (NFD), et les signes combinants issus de la décomposition de caractères précomposés (accents, dakuten, etc.) sont traités avec indulgence, dans un seul sens.
  - Un caractère sans signe trouve aussi le caractère avec signe (« e » trouve « è », « は » trouve « ば », « resu » trouve « Résumé »).
  - Un caractère avec signe ne trouve que le caractère portant le même signe (« é » ne trouve pas « e »).
  - La position n'importe pas (« はあ » trouve « ばあ »).
- Les caractères qui ne se décomposent pas restent, comme aujourd'hui, des caractères distincts (« ø » et « o », « ł » et « l », « ß » et « ss », etc.).
- Les caractères qui se saisissent d'emblée comme des caractères distincts, tels que les syllabes du hangul, les voyelles et les marques de ton du thaï, ou les signes vocaliques du dévanagari, continuent d'être comparés comme de simples caractères, comme aujourd'hui.

## Ce que nous voulons savoir

1. En français canadien, existe-t-il des paires de caractères ou de façons d'écrire qui ne deviennent pas équivalents avec la normalisation et la décomposition ci-dessus, mais que les utilisateurs voudraient voir traités comme identiques dans une recherche, à la manière des hiragana et des katakana en japonais? Voici des exemples possibles (ne retenez que ceux qui s'appliquent au français canadien).
   - Deux systèmes d'écriture servant à noter la même langue
   - Formes d'un caractère qui varient selon la position, comme la forme en fin de mot
   - Caractères qui ne se décomposent pas et la graphie qu'on saisit souvent à leur place
   - Variations dans la distinction de caractères semblables
   - Types de chiffres
   - Caractères simplifiés et caractères traditionnels
   - États intermédiaires de la saisie au clavier qui diffèrent du caractère achevé
2. Pour chacun, faut-il l'équivalence dans les deux sens, ou dans un seul sens (de quoi vers quoi)?
3. La décomposition prévue risque-t-elle de produire des résultats gênants pour les utilisateurs du français canadien? Par exemple, en russe, « й » se décompose en « и » et un signe, de sorte que « и » trouve désormais « йогурт ». Que ressent-on lorsqu'un caractère considéré comme distinct dans la langue se met à correspondre à une saisie sans signe?

## Comment répondre

Écrivez votre réponse dans /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/fr-rCA.md, sous la forme suivante. Rédigez-la en anglais, mais écrivez les caractères et les mots d'exemple en français canadien.

- `## Patterns` : pour chaque paire, les caractères (avec leurs points de code), le sens (dans les deux sens, ou de quoi vers quoi), la fréquence à laquelle le cas se présente, des exemples concrets comme des noms d'applications existant réellement sur Android, et le degré de nécessité (must / nice to have / not needed)
- `## Effects of the planned decomposition` : s'il y a des cas gênants, ces exemples et la raison; sinon, « none »
- `## Notes` : les points sur lesquels vous avez hésité ou dont vous n'êtes pas certain

S'il n'y a rien qui s'applique, écrivez « none » sous `## Patterns`. Il n'est pas nécessaire d'en inventer.
