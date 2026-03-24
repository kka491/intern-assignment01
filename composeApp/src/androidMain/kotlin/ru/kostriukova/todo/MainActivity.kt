package ru.kostriukova.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import ru.kostriukova.feature.TodoScreen
import ru.kostriukova.feature.di.androidStorageModule
import ru.kostriukova.feature.di.todoModule

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (GlobalContext.getOrNull() == null) {
            startKoin {
                androidContext(this@MainActivity)
                androidLogger(Level.DEBUG)
                modules(listOf(todoModule, androidStorageModule))
            }
        }

        setContent {
            MaterialTheme {
                Surface {
                    TodoScreen()
                }
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    TodoScreen()
}