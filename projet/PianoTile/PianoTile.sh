#!/bin/bash
RACINE=$PWD

cd "$(dirname "$0")"
python3 app/game.py

cd "$RACINE"