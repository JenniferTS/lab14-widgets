# Laboratorio 14: Widgets con Jetpack Glance

Programación en Móviles (Tecsup) · Sharon Jennifer Trujillo Sulca · Grupo D · Ciclo 4

| Parte | Qué hay | Tag |
|---|---|---|
| Parte guiada | Dependencias de Glance, `SimpleWidget`, `SimpleWidgetContent`, `simple_widget_info.xml` y el receiver en el manifest | `parte-guiada` |
| Ejercicio 1 | `RutasActivity` (segunda vista) y botón "Ver rutas" en el widget | `ejercicio1` |
| Ejercicio final | Widget **Próximo micro** de GoWayki (Arequipa) | `ejercicio-final` |

## Widget "Próximo micro"

Muestra cuánto falta para el siguiente micro de la ruta favorita. Las frecuencias son de ejemplo (no es tiempo real): salidas desde las 5:30 hasta las 22:30 cada N minutos según la ruta.

- Tres tamaños con `SizeMode.Responsive`: pequeño (ruta y minutos), ancho (con botones) y grande (con la lista de otras rutas).
- **Cambiar ruta** guarda la ruta favorita con `updateAppWidgetState` y vuelve a dibujar el widget.
- **Actualizar** recalcula los minutos con la hora actual.
- Tocar la tarjeta abre `RutasActivity` con la ruta resaltada.
- Colores de GoWayki en versión clara y oscura (`GlanceTheme` + `ColorProviders`).

## Cómo correrlo

Abrir la carpeta en Android Studio, ejecutar el módulo `app` y agregar el widget desde la pantalla de inicio (mantener presionado, Widgets, Lab14 Widgets). Las pruebas (`app/src/test`) usan Robolectric solo para comprobar que el widget se compone sin fallar.
