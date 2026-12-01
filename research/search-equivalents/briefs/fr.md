Répondez en tant qu'utilisateur d'Android dont la langue maternelle est le français (France).

## Contexte

Caret Launcher est une application d'accueil pour Android dont le clavier est toujours affiché. À chaque caractère saisi dans le champ de recherche, elle cherche des applications. La recherche porte sur les noms des applications et sur les chaînes de recherche que l'utilisateur a lui-même enregistrées. Il existe trois types de correspondance : exacte, par préfixe (le début concorde) et partielle (la concordance se trouve au milieu).

Actuellement, avant la comparaison, la requête et le nom de l'application subissent tous deux la normalisation suivante :

1. NFKC d'Unicode (les lettres et chiffres pleine chasse deviennent demi-chasse, les katakana demi-chasse deviennent pleine chasse)
2. Passage en minuscules
3. Traitement propre au japonais : les katakana sont convertis en hiragana. En japonais, un même mot s'écrit aussi bien en hiragana qu'en katakana ; ainsi, « あ » permet de trouver « アプリ » et « ア » permet de trouver « あぷり ».

En plus de cela, nous prévoyons ce qui suit :

- Décomposer chaque caractère en décomposition canonique Unicode (NFD) et traiter avec indulgence, dans un seul sens, les signes combinants (accents, dakuten, etc.) issus de la décomposition de caractères précomposés.
  - Un caractère sans signe trouve aussi le caractère avec signe (« e » trouve « è », « は » trouve « ば », « resu » trouve « Résumé »).
  - Un caractère avec signe ne trouve que les caractères portant le même signe (« é » ne trouve pas « e »).
  - La position n'importe pas (« はあ » trouve « ばあ »).
- Les caractères qui ne se décomposent pas restent des caractères distincts, comme aujourd'hui (« ø » et « o », « ł » et « l », « ß » et « ss », etc.).
- Les caractères qui sont par nature saisis comme des caractères distincts, comme les syllabes du hangeul, les voyelles et les marques de ton du thaï, ou les signes vocaliques du dévanagari, sont comparés comme des caractères ordinaires, comme aujourd'hui.

## Ce que nous voulons savoir

1. En français (France), existe-t-il des paires de caractères ou de façons d'écrire que la normalisation et la décomposition ci-dessus ne rendent pas identiques, mais que les utilisateurs voudraient voir traitées comme identiques dans une recherche, à l'image de « hiragana et katakana » en japonais ? Voici des exemples possibles (ne retenez que ceux qui s'appliquent au français (France)).
   - Deux systèmes d'écriture servant à écrire la même langue
   - Formes d'un caractère qui changent selon la position, comme les formes finales
   - Caractères qui ne se décomposent pas et la façon dont on les remplace couramment à la saisie
   - Variations dans la distinction entre caractères semblables
   - Types de chiffres
   - Caractères chinois simplifiés et traditionnels
   - États intermédiaires de la saisie au clavier qui diffèrent du caractère final
2. Pour chacun, faut-il l'égalité dans les deux sens, ou dans un seul sens (de quoi vers quoi) ?
3. La décomposition prévue risque-t-elle de produire des résultats gênants pour les utilisateurs du français (France) ? Par exemple, en russe, « й » se décompose en « и » et un signe ; avec la décomposition, « и » trouverait donc « йогурт ». Que ressentent les utilisateurs lorsque des caractères considérés comme distincts dans leur langue sont trouvés par une saisie sans signe ?

## Format de la réponse

Écrivez dans /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/fr.md sous la forme suivante. Rédigez en anglais, et écrivez les caractères et les mots d'exemple en français (France).

- `## Patterns` : pour chaque paire, les caractères (avec leurs points de code), le sens (dans les deux sens, ou de quoi vers quoi), la fréquence à laquelle cela se produit, des exemples réels de noms d'applications sur Android, etc., et le degré de nécessité de l'inclure (must / nice to have / not needed)
- `## Effects of the planned decomposition` : s'il y a des exemples gênants, l'exemple et la raison. Sinon, « none »
- `## Notes` : les points sur lesquels vous avez hésité ou dont vous n'êtes pas certain

S'il n'y a rien qui convienne, écrivez « none » sous `## Patterns`. Inutile d'en inventer.
