package br.med.televida.pocagora

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import br.med.televida.pocagora.controller.AndroidVideoCallController
import br.med.televida.pocagora.ui.CallScreen
import br.med.televida.pocagora.usecase.VideoCallUseCase
import br.med.televida.pocagora.viewmodel.CallViewModel

class MainActivity : ComponentActivity() {

    /**
     * Launcher responsável por solicitar múltiplas permissões
     */
    private val requestPermissionsLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val allGranted = permissions.values.all { it }

            if (allGranted) {
                loadApp()
            } else {
                finish()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        requestPermissionsLauncher.launch(
            arrayOf(
                Manifest.permission.CAMERA,
                Manifest.permission.RECORD_AUDIO
            )
        )
    }

    /**
     * UI Compose carregada somente após permissões concedidas
     */
    private fun loadApp() {
        setContent {

            // Controller ANDROID (depende de Context + Lifecycle)
            val controller = remember {
                AndroidVideoCallController(
                    context = this,
                    coroutineScope = lifecycleScope
                )
            }

            // UseCase multiplataforma
            val useCase = remember {
                VideoCallUseCase(controller)
            }

            // ViewModel commonMain (100% agnóstico)
            val viewModel = remember {
                CallViewModel(useCase)
            }

            CallScreen(
                viewModel = viewModel,
                controller = controller
            )
        }
    }
}

/**
 * Preview apenas para layout (NÃO usa Agora)
 */
@Preview(showBackground = true)
@Composable
fun AppAndroidPreview() {
    // Não instanciamos Agora no Preview de propósito
}
