package com.sambinelli.todolistroomp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.sambinelli.todolistroomp1.navigation.TodoNavHost
import com.sambinelli.todolistroomp1.ui.theme.ToDoListRoomP1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()  //permite usar toda tela, se necessario
        setContent {
            Box(
                modifier = Modifier
                    .safeDrawingPadding()  //colocar por fora do app/thema para proteger areas das barras de ferramenta
            ) {
                ToDoListRoomP1Theme {
                    TodoNavHost()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TodoPreview() {
    ToDoListRoomP1Theme {
        TodoNavHost()
    }
}




