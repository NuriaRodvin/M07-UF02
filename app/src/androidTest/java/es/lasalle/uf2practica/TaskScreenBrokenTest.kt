package es.lasalle.uf2practica

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import es.lasalle.uf2practica.ui.theme.UF2PracticaTheme

/**
 * Tests que FALLAN intencionalmente - ARREGLAR
 * 
 * INSTRUCCIONES:
 * Estos tests contienen errores intencionales que debes encontrar y corregir.
 * Ejecuta los tests, lee los mensajes de error, y modifica el código de los tests
 * para que pasen correctamente.
 * 
 * TIEMPO ESTIMADO: 45-60 minutos
 */
@RunWith(AndroidJUnit4::class)
class TaskScreenBrokenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    /**
     * TAREA: Corrige el texto esperado en el test
     */
    @Test
    fun fabButtonTextIsCorrect() {
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen()
            }
        }
        // Antes buscaba "Añadir", pero en la UI el botón se llama "Agregar".
        composeTestRule.onNodeWithTag("add_task_fab").performClick()
        composeTestRule.onNodeWithText("Agregar").assertIsDisplayed()
    }

    /**
     * TAREA: Corrige el número esperado en el assertion
     */

    /*
    *  - Al iniciar la pantalla no hay tareas en el ViewModel.
     *  - El contador debe mostrar "0 tareas pendientes".
     */
    @Test
    fun counterShowsCorrectPendingCount() {
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen()
            }
        }
        // El test esperaba "2 tareas pendientes", pero la pantalla muestra "0".
        composeTestRule.onNodeWithTag("task_counter")
            .assertTextEquals("0 tareas pendientes")
    }

    /**
     * TAREA: Corrige el contentDescription esperado
     */
    /*  - Preparo un ViewModel con una tarea de prueba.
     *  - Pinto la TaskScreen con ese ViewModel.
     *  - Busco el icono de eliminar por su contentDescription real.
     */
    @Test
    fun deleteButtonHasCorrectContentDescription() {
        val viewModel = TaskViewModel()
        viewModel.addTask("Test Task")
        
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen(viewModel = viewModel)
            }
        }
        // Antes buscaba "delete_task", pero en la UI el icono tiene contentDescription "eliminar".
        composeTestRule.onNodeWithContentDescription("eliminar").assertIsDisplayed()
    }
}