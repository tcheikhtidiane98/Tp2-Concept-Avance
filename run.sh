#!/bin/bash
# Script d'exécution pour le projet JSON Library

echo "================================================"
echo "      JSON Serializer/Deserializer - Run        "
echo "================================================"
echo ""

# Vérifier si le projet est compilé
if [ ! -d "bin" ] || [ -z "$(ls -A bin)" ]; then
    echo "Le projet n'est pas compilé. Compilation en cours..."
    ./build.sh
    echo ""
fi

# Exécuter les tests
echo "Exécution des tests..."
echo ""
java -cp bin com.company.test.MainClass
