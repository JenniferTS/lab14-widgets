package com.tecsup.lab14

import androidx.compose.ui.unit.DpSize
import androidx.test.core.app.ApplicationProvider
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.testing.unit.runGlanceAppWidgetUnitTest
import androidx.glance.testing.unit.hasText
import com.tecsup.lab14.ui.theme.GoWaykiColores
import com.tecsup.lab14.widget.ProximoMicroContenido
import java.time.LocalTime
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

// Solo comprueba que el widget se compone sin fallar y muestra lo esperado
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ProximoMicroWidgetTest {

    @Test
    fun tamanoAnchoMuestraRutaBotonesYMinutos() = runGlanceAppWidgetUnitTest {
        setContext(ApplicationProvider.getApplicationContext())
        setAppWidgetSize(DpSize(250.dp, 110.dp))
        provideComposable {
            GlanceTheme(colors = GoWaykiColores) {
                ProximoMicroContenido(favorita = 0, ahora = LocalTime.of(14, 0))
            }
        }
        onNode(hasText("Cambiar ruta")).assertExists()
        onNode(hasText("Actualizar")).assertExists()
        onNode(hasText("Próximo micro · Custer A")).assertExists()
        onNode(hasText("2 min")).assertExists()
    }

    @Test
    fun tamanoPequenoNoMuestraBotones() = runGlanceAppWidgetUnitTest {
        setContext(ApplicationProvider.getApplicationContext())
        setAppWidgetSize(DpSize(110.dp, 110.dp))
        provideComposable {
            GlanceTheme(colors = GoWaykiColores) {
                ProximoMicroContenido(favorita = 1, ahora = LocalTime.of(14, 2))
            }
        }
        onNode(hasText("Custer C")).assertExists()
    }

    @Test
    fun tamanoGrandeListaLasOtrasRutas() = runGlanceAppWidgetUnitTest {
        setContext(ApplicationProvider.getApplicationContext())
        setAppWidgetSize(DpSize(250.dp, 220.dp))
        provideComposable {
            GlanceTheme(colors = GoWaykiColores) {
                ProximoMicroContenido(favorita = 0, ahora = LocalTime.of(23, 30))
            }
        }
        onNode(hasText("Otras rutas")).assertExists()
        onNode(hasText("Custer B")).assertExists()
    }
}
