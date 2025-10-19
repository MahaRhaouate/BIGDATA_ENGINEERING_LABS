#!/usr/bin/env python3
import sys

current_word = None
current_count = 0

for line in sys.stdin:
    line = line.strip()
    if not line:
        continue

    # On sépare le mot et le compte
    parts = line.split('\t')
    if len(parts) != 2:
        continue

    word, count = parts
    try:
        count = int(count)
    except ValueError:
        continue

    # Si on est toujours sur le même mot, on ajoute
    if current_word == word:
        current_count += count
    else:
        # sinon on affiche le mot précédent
        if current_word is not None:
            print(f"{current_word}\t{current_count}")
        current_word = word
        current_count = count

# affichage du dernier mot
if current_word is not None:
    print(f"{current_word}\t{current_count}")
