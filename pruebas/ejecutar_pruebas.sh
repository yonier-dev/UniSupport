#!/usr/bin/env bash
# Compila el proyecto, ejecuta todas las pruebas y guarda las evidencias.
# Uso (desde la raiz del proyecto):  bash pruebas/ejecutar_pruebas.sh
set -u
cd "$(dirname "$0")/.." || exit 1

mkdir -p out pruebas/evidencias || exit 1
javac -encoding UTF-8 -d out $(find src pruebas -name '*.java') || exit 1

fallas=0
for prueba in PruebaCola PruebaArbol PruebaSistema; do
    java -cp out "$prueba" > "pruebas/evidencias/$prueba.txt" 2>&1 || fallas=1
    tail -n 1 "pruebas/evidencias/$prueba.txt"
done

verificar_menu() {
    local caso="$1"
    shift
    local evidencia="pruebas/evidencias/menu_$caso.txt"
    local esperado

    if ! java -cp out Main < "pruebas/datos/$caso.txt" > "$evidencia" 2>&1; then
        echo "Menu $caso: ejecucion fallida. Consulta $evidencia." >&2
        return 1
    fi

    for esperado in "$@" "Gracias por utilizar UniSupport."; do
        if ! grep -Fq -- "$esperado" "$evidencia"; then
            echo "Menu $caso: falta '$esperado' en $evidencia." >&2
            return 1
        fi
    done

    echo "Menu $caso: correcto. Evidencia en $evidencia."
}

verificar_menu caso_normal "Solicitud registrada correctamente." \
    "Solicitud asignada para atencion:" "Solicitudes encontradas:" \
    "Total de solicitudes: 3" "Solicitudes pendientes: 1" \
    "Solicitudes en atencion: 2" || fallas=1

verificar_menu caso_limite "No hay solicitudes registradas en el sistema." \
    "No hay solicitudes pendientes." "No hay solicitudes con ese estado." \
    "Total de solicitudes: 0" "Total de solicitudes: 1" \
    "Solicitudes en atencion: 1" || fallas=1

verificar_menu caso_error "Ingrese una opcion numerica." "Opcion no valida." \
    "No fue posible registrar la solicitud." "Debes seleccionar una opcion existente" \
    "No se encontro solicitud" "No fue posible cambiar el estado." \
    "No fue posible cancelar la solicitud." "Estado no valido." || fallas=1

exit $fallas
