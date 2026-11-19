package com.tecsup.lab14.widget

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Button
import androidx.glance.LocalContext
import androidx.glance.LocalSize
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.appWidgetBackground
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.ColumnScope
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.tecsup.lab14.RutasActivity
import com.tecsup.lab14.Ruta
import com.tecsup.lab14.minutosParaProximo
import com.tecsup.lab14.rutasArequipa
import com.tecsup.lab14.ui.theme.GoWaykiColores
import java.time.LocalTime
import java.time.format.DateTimeFormatter

val RUTA_FAVORITA = intPreferencesKey("ruta_favorita")

private val PEQUENO = DpSize(110.dp, 110.dp)
private val ANCHO = DpSize(250.dp, 110.dp)
private val GRANDE = DpSize(250.dp, 220.dp)

class ProximoMicroWidget : GlanceAppWidget() {

    override val sizeMode = SizeMode.Responsive(setOf(PEQUENO, ANCHO, GRANDE))

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme(colors = GoWaykiColores) {
                val prefs = currentState<Preferences>()
                val favorita = (prefs[RUTA_FAVORITA] ?: 0).coerceIn(rutasArequipa.indices)
                ProximoMicroContenido(favorita, LocalTime.now())
            }
        }
    }
}

@Composable
fun ProximoMicroContenido(favorita: Int, ahora: LocalTime) {
    val context = LocalContext.current
    val size = LocalSize.current
    val ruta = rutasArequipa[favorita]
    val abrirRuta = Intent(context, RutasActivity::class.java).putExtra("ruta_id", ruta.id)

    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .appWidgetBackground()
            .background(GlanceTheme.colors.widgetBackground)
            .cornerRadius(24.dp)
            .padding(12.dp)
            .clickable(actionStartActivity(abrirRuta))
    ) {
        if (size.width < ANCHO.width) {
            TarjetaCompacta(ruta, ahora)
        } else {
            TarjetaAncha(ruta, ahora, mostrarOtras = size.height >= GRANDE.height, favorita)
        }
    }
}

@Composable
private fun ColumnScope.TarjetaCompacta(ruta: Ruta, ahora: LocalTime) {
    Text(
        "Próximo micro",
        style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 11.sp)
    )
    Text(
        ruta.nombre,
        style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    )
    Spacer(GlanceModifier.defaultWeight())
    Text(textoMinutos(ruta, ahora), style = estiloMinutos(26))
    Text(
        "→ ${ruta.destino}",
        maxLines = 1,
        style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 11.sp)
    )
}

@Composable
private fun ColumnScope.TarjetaAncha(ruta: Ruta, ahora: LocalTime, mostrarOtras: Boolean, favorita: Int) {
    Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = GlanceModifier.defaultWeight()) {
            Text(
                "Próximo micro · ${ruta.nombre}",
                maxLines = 1,
                style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            )
            Text(
                "${ruta.origen} → ${ruta.destino}",
                maxLines = 1,
                style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 11.sp)
            )
        }
        Text(textoMinutos(ruta, ahora), style = estiloMinutos(26))
    }
    if (mostrarOtras) {
        Spacer(GlanceModifier.height(8.dp))
        Text(
            "Otras rutas",
            style = TextStyle(color = GlanceTheme.colors.secondary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        )
        rutasArequipa.forEachIndexed { i, otra ->
            if (i != favorita) {
                Row(modifier = GlanceModifier.fillMaxWidth().padding(vertical = 2.dp)) {
                    Text(
                        otra.nombre,
                        modifier = GlanceModifier.defaultWeight(),
                        style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 12.sp)
                    )
                    Text(
                        textoMinutos(otra, ahora),
                        style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }
    Spacer(GlanceModifier.defaultWeight())
    Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Button(text = "Cambiar ruta", onClick = actionRunCallback<CambiarRutaAction>())
        Spacer(GlanceModifier.width(8.dp))
        Button(text = "Actualizar", onClick = actionRunCallback<ActualizarAction>())
        Spacer(GlanceModifier.defaultWeight())
        Text(
            "a las ${ahora.format(HORA)}",
            style = TextStyle(color = GlanceTheme.colors.onSurface, fontSize = 10.sp)
        )
    }
}

private val HORA = DateTimeFormatter.ofPattern("HH:mm")

private fun textoMinutos(ruta: Ruta, ahora: LocalTime): String =
    when (val min = minutosParaProximo(ruta, ahora)) {
        null -> "Sin servicio"
        0 -> "Ahora"
        else -> "$min min"
    }

@Composable
private fun estiloMinutos(tamano: Int) = TextStyle(
    color = GlanceTheme.colors.primary,
    fontSize = tamano.sp,
    fontWeight = FontWeight.Bold
)

class CambiarRutaAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        updateAppWidgetState(context, glanceId) { prefs ->
            prefs[RUTA_FAVORITA] = ((prefs[RUTA_FAVORITA] ?: 0) + 1) % rutasArequipa.size
        }
        ProximoMicroWidget().update(context, glanceId)
    }
}

class ActualizarAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        ProximoMicroWidget().update(context, glanceId)
    }
}
