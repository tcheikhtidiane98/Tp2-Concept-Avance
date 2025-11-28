#!/bin/bash

echo "================================================"
echo "Compilation du projet JSON Serializer/Deserializer"
echo "================================================"

cd /app/src

echo "Compilation des annotations..."
javac com/company/jsonlib/annotations/*.java

echo "Compilation des fields..."
javac com/company/jsonlib/fields/*.java

echo "Compilation des introspectors..."
javac com/company/jsonlib/instrospectors/*.java

echo "Compilation de JsonTool..."
javac com/company/jsonlib/*.java

echo "Compilation des tests..."
javac com/company/test/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Compilation réussie!"
    echo ""
    echo "Pour exécuter les tests, lancez:"
    echo "  ./run_tests.sh"
    echo ""
    echo "Ou directement:"
    echo "  cd /app/src && java com.company.test.MainClass"
else
    echo ""
    echo "✗ Erreur de compilation"
    exit 1
fi
