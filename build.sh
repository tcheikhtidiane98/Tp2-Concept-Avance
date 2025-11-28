#!/bin/bash
# Script de compilation pour le projet JSON Library

echo "================================================"
echo "      JSON Serializer/Deserializer - Build      "
echo "================================================"
echo ""

# Couleurs
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Dossiers
SRC_DIR="src"
BIN_DIR="bin"

# Nettoyer le dossier bin
echo "${YELLOW}1. Nettoyage du dossier bin...${NC}"
rm -rf "$BIN_DIR"/*
mkdir -p "$BIN_DIR"
echo "${GREEN}✓ Nettoyage terminé${NC}"
echo ""

# Compiler
echo "${YELLOW}2. Compilation du projet...${NC}"
cd "$SRC_DIR"

# Trouver tous les fichiers Java
FILES=$(find . -name "*.java")

# Compiler tous les fichiers
javac -d "../$BIN_DIR" $FILES

if [ $? -eq 0 ]; then
    echo "${GREEN}✓ Compilation réussie!${NC}"
    echo ""
    echo "${GREEN}Fichiers compilés dans: $BIN_DIR${NC}"
    cd ..
    echo ""
    echo "Pour exécuter les tests:"
    echo "  ./run.sh"
    echo "  OU"
    echo "  java -cp bin com.company.test.MainClass"
    exit 0
else
    echo "${RED}✗ Erreur de compilation${NC}"
    cd ..
    exit 1
fi
