#!/bin/bash

ROUND=$1
DIR="codeforces/practice/virtual/round_$ROUND"

mkdir -p $DIR

# problems
for p in A B C D E; do
    sed -E "s/public class Main/class $p/; s/class Main/class $p/" templates/java/Main.java > "$DIR/$p.java"
done


echo "Created round folder: $DIR"