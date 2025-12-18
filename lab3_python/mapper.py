#!/usr/bin/env python3
import sys

# input comes from standard input STDIN
for line in sys.stdin:
    line = line.strip()        # remove leading/trailing spaces
    words = line.split()       # split line into words
    for word in words:
        # write results to STDOUT
        print(f"{word}\t1")
