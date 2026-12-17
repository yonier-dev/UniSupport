#!/usr/bin/env bash
# Compila el proyecto, ejecuta todas las pruebas y guarda las evidencias.
# Uso (desde la raiz del proyecto):  bash pruebas/ejecutar_pruebas.sh
set -u
cd "$(dirname "$0")/.."

mkdir -p out pruebas/evidencias
javac -encoding UTF-8 -d out $(find src pruebas -name '*.java') || exit 1

fallas=0
for prueba in PruebaCola PruebaArbol PruebaSistema; do
    java -cp out "$prueba" > "pruebas/evidencias/$prueba.txt" || fallas=1
    tail -n 1 "pruebas/evidencias/$prueba.txt"
done

for caso in caso_normal caso_limite caso_error; do
    java -cp out Main < "pruebas/datos/$caso.txt" > "pruebas/evidencias/menu_$caso.txt"
    echo "Menu $caso: evidencia en pruebas/evidencias/menu_$caso.txt"
done

exit $fallas
