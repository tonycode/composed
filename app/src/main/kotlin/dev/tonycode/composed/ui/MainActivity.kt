package dev.tonycode.composed.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import dev.tonycode.composed.common.designsystem.ui.preview.FontScalePreviews
import dev.tonycode.composed.common.designsystem.ui.preview.LightDarkPreviews
import dev.tonycode.composed.ui.components.DemoAppCard
import dev.tonycode.composed.ui.theme.ComposedAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ComposedApp()
        }
    }
}

@Composable
private fun ComposedApp() {
    ComposedAppTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            val context = LocalContext.current

            // list scrolls under the system bars, its first and last items stay clear of them
            val systemBars = WindowInsets.systemBars.asPaddingValues()

            LazyColumn(
                modifier =
                    Modifier
                        .windowInsetsPadding(WindowInsets.systemBars.only(WindowInsetsSides.Horizontal))
                        .fillMaxWidth(),
                contentPadding =
                    PaddingValues(
                        start = 24.dp,
                        top = systemBars.calculateTopPadding() + 32.dp,
                        end = 24.dp,
                        bottom = systemBars.calculateBottomPadding() + 32.dp,
                    ),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                items(demoApps) { demoApp ->
                    DemoAppCard(demoApp) {
                        demoApp.launcher.invoke(context)
                    }
                }
            }
        }
    }
}

@LightDarkPreviews
@FontScalePreviews
@Composable
private fun ComposedAppPreview() {
    ComposedApp()
}
