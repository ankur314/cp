#!/bin/bash

ROUND=$1
DIR="codeforces/contests/round_$ROUND"

mkdir -p $DIR

# problems
for p in A B C D E; do
    cp templates/java/Main.java $DIR/$p.java
done


echo "Created round folder: $DIR"