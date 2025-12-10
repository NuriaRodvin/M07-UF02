package es.lasalle.uf2practica

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import es.lasalle.uf2practica.ui.theme.UF2PracticaTheme

/**
 * Tests para IMPLEMENTAR desde cero - CREAR
 * 
 * INSTRUCCIONES:
 * Implementa los siguientes tests de Compose UI. Cada test debe verificar
 * una funcionalidad específica de la aplicación. Usa las funciones de test
 * de Compose como onNodeWithTag, onNodeWithText, performClick, etc.
 */
@RunWith(AndroidJUnit4::class)
class TaskScreenToImplementTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    /**
     * TAREA 1: Verificar que se abre el diálogo al tocar el FAB
     * 
     * PASOS:
     * 1. Renderizar TaskScreen
     * 2. Hacer click en el FAB (tag: "add_task_fab")
     * 3. Verificar que el diálogo aparece (tag: "add_task_dialog")
     */
    @Test
    fun clickingFabOpensAddTaskDialog() {
        // TODO: Implementar test
        // Primero pinto la pantalla principal de tareas.
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen()
            }
        }

        // 2. Hago click en el FAB usando su testTag.
        composeTestRule.onNodeWithTag("add_task_fab").performClick()

        // 3. Compruebo que el diálogo de añadir tarea se muestra.
        composeTestRule.onNodeWithTag("add_task_dialog").assertIsDisplayed()
    }


    /**
     * TAREA 2: Verificar que se puede marcar una tarea como completada
     * 
     * PASOS:
     * 1. Crear ViewModel con una tarea
     * 2. Renderizar TaskScreen con el ViewModel
     * 3. Hacer click en el checkbox de la tarea
     * 4. Verificar que el contador se actualiza correctamente
     */
    @Test
    fun canMarkTaskAsCompleted() {
        // 1. Creo un ViewModel con una tarea pendiente.
        val viewModel = TaskViewModel().apply {
            addTask("Tarea 1")
        }

        // 2. Pinto la pantalla usando ese ViewModel.
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen(viewModel = viewModel)
            }
        }

        // 3. Localizo el checkbox de la primera tarea.
        // El tag "task_checkbox_1" es un ejemplo basado en la práctica.
        val checkbox = composeTestRule.onNodeWithTag("task_checkbox_1")

        // Antes de pulsar, debería estar desmarcado.
        checkbox.assertIsOff()

        // Marco la tarea como completada.
        checkbox.performClick()

        // Después de pulsar, el checkbox debe estar marcado.
        checkbox.assertIsOn()

        // 4. Opcional: también puedo comprobar que el contador pasa a 0 tareas pendientes.
        composeTestRule.onNodeWithTag("task_counter")
            .assertTextEquals("0 tareas pendientes")
    }


    /**
     * TAREA 3: Verificar que se actualiza el contador al completar tarea
     * 
     * PASOS:
     * 1. Crear ViewModel con 3 tareas
     * 2. Renderizar TaskScreen
     * 3. Marcar 1 tarea como completada
     * 4. Verificar que el contador muestra "2 tareas pendientes"
     */
    @Test
    fun counterUpdatesWhenTaskCompleted() {
        // 1. ViewModel con 3 tareas sin completar.
        val viewModel = TaskViewModel().apply {
            addTask("Tarea 1")
            addTask("Tarea 2")
            addTask("Tarea 3")
        }

        // 2. Pinto la pantalla con ese ViewModel.
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen(viewModel = viewModel)
            }
        }

        // Antes de completar ninguna tarea, debe haber 3 pendientes.
        composeTestRule.onNodeWithTag("task_counter")
            .assertTextEquals("3 tareas pendientes")

        // 3. Completo la primera tarea.
        composeTestRule.onNodeWithTag("task_checkbox_1").performClick()

        // 4. Ahora el contador debe indicar 2 tareas pendientes.
        composeTestRule.onNodeWithTag("task_counter")
            .assertTextEquals("2 tareas pendientes")
    }


    /**
     * TAREA 4: Verificar que se puede eliminar una tarea
     * 
     * PASOS:
     * 1. Crear ViewModel con 2 tareas
     * 2. Renderizar TaskScreen
     * 3. Hacer click en botón eliminar de una tarea
     * 4. Verificar que la tarea ya no existe
     * 5. Verificar que el contador se actualiza
     */
    @Test
    fun canDeleteTask() {
        // 1. ViewModel con dos tareas.
        val viewModel = TaskViewModel().apply {
            addTask("Tarea 1")
            addTask("Tarea 2")
        }

        // 2. Pinto la pantalla con ese estado.
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen(viewModel = viewModel)
            }
        }

        // Ambas tareas se muestran al principio.
        composeTestRule.onNodeWithText("Tarea 1").assertIsDisplayed()
        composeTestRule.onNodeWithText("Tarea 2").assertIsDisplayed()

        // 3. Pulso el botón eliminar de la primera tarea.
        // Aquí uso un testTag "task_delete_1"; si no existe,
        // también puedes usar onNodeWithContentDescription("eliminar").
        composeTestRule.onNodeWithTag("task_delete_1").performClick()

        // 4. Compruebo que la tarea 1 ya no existe en la lista.
        composeTestRule.onNodeWithText("Tarea 1").assertDoesNotExist()

        // 5. Al quedar solo una tarea pendiente, el contador debe mostrarlo.
        composeTestRule.onNodeWithTag("task_counter")
            .assertTextEquals("1 tareas pendientes")
    }


    /**
     * TAREA 5: Verificar que se puede añadir una tarea nueva
     * 
     * PASOS:
     * 1. Renderizar TaskScreen
     * 2. Abrir diálogo de añadir tarea
     * 3. Escribir título en el campo de texto
     * 4. Hacer click en "Agregar"
     * 5. Verificar que la tarea aparece en la lista
     */
    @Test
    fun canAddNewTask() {
        // 1. Pinto la pantalla sin tareas iniciales.
        composeTestRule.setContent {
            UF2PracticaTheme {
                TaskScreen()
            }
        }

        // 2. Abro el diálogo pulsando el FAB.
        composeTestRule.onNodeWithTag("add_task_fab").performClick()
        composeTestRule.onNodeWithTag("add_task_dialog").assertIsDisplayed()

        val newTaskTitle = "Tarea añadida desde el test"

        // 3. Escribo el título en el TextField del diálogo.
        // El testTag "task_title_input" es un ejemplo basado en la práctica.
        composeTestRule.onNodeWithTag("task_title_input")
            .performTextInput(newTaskTitle)

        // 4. Pulso el botón "Agregar". Puedes localizarlo por texto
        // o por tag si tu UI tiene uno (por ejemplo "confirm_add_task").
        composeTestRule.onNodeWithText("Agregar").performClick()

        // 5. Compruebo que la nueva tarea aparece en la lista.
        composeTestRule.onNodeWithText(newTaskTitle).assertIsDisplayed()
    }
}