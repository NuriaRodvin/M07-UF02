package es.lasalle.uf2practica

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import es.lasalle.uf2practica.ui.theme.UF2PracticaTheme

/**
 * Tests que funcionan correctamente - NO TOCAR
 * Estos tests están bien implementados y deben pasar sin problemas.
 */
@RunWith(AndroidJUnit4::class)
class TaskScreenWorkingTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun fabIsVisible() {
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen()
            }
        }
        
        composeTestRule.onNodeWithTag("add_task_fab").assertIsDisplayed()
    }

    @Test
    fun emptyStateIsShownWhenNoTasks() {
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen()
            }
        }
        
        composeTestRule.onNodeWithTag("empty_state").assertIsDisplayed()
    }

    @Test
    fun fabHasCorrectContentDescription() {
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen()
            }
        }
        
        composeTestRule.onNodeWithContentDescription("Agregar tarea").assertIsDisplayed()
    }
}