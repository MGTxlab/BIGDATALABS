#!/usr/bin/env python3
import sys

current_word = None
current_count = 0

for line in sys.stdin:
    line = line.strip()

    # split key/value on tab
    try:
        word, count = line.split('\t', 1)
        count = int(count)
    except ValueError:
        continue   # ignore malformed lines

    # Hadoop streaming sends keys sorted → grouping happens automatically
    if current_word == word:
        current_count += count
    else:
        if current_word is not None:
            print(f"{current_word}\t{current_count}")
        current_word = word
        current_count = count

# don't forget the last key!
if current_word is not None:
    print(f"{current_word}\t{current_count}")
