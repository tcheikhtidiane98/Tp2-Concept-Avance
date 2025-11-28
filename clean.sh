#!/bin/bash
# Script de nettoyage pour le projet JSON Library

echo "Nettoyage du projet..."

# Supprimer les fichiers compilés
rm -rf bin/*
find src -name "*.class" -delete

echo "✓ Nettoyage terminé!"
echo "Pour recompiler: ./build.sh"
