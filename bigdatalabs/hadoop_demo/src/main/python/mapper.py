#!/usr/bin/env python3
import sys

# input comes from standard input (STDIN)
for line in sys.stdin:
    line = line.strip()  # remove leading/trailing whitespaces
    words = line.split()  # split line into words
    for word in words:
        # convert to lowercase and print with tab separator
        print(f"{word.lower()}\t1")
