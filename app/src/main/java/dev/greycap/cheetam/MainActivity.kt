package dev.greycap.cheetam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.greycap.cheetam.ui.theme.CheetaMTheme
import dev.greycap.templates.android_library.DemoLibrary
import dev.greycap.templates.kotlin_library.KotlinLibrary
import dev.greycap.templates.feature.domain.FeatureDomain
import dev.greycap.templates.feature.presentation.FeaturePresentation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        KotlinLibrary()
        DemoLibrary()
        FeatureDomain()
        FeaturePresentation()

        setContent {
            CheetaMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val androidLib = DemoLibrary().hello()
                    val kotlinLib = KotlinLibrary().hello()

                    Greeting(
                        name = "$androidLib and $kotlinLib",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CheetaMTheme {
        Greeting("Android")
    }
}