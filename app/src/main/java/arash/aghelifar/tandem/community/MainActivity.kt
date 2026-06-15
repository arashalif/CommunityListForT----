package arash.aghelifar.tandem.community

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import arash.aghelifar.tandem.community.presentation.CommunityRoute
import arash.aghelifar.tandem.community.presentation.CommunityViewModel
import arash.aghelifar.tandem.community.ui.theme.TandemCommunityTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: CommunityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TandemCommunityTheme {
                CommunityRoute(viewModel = viewModel)
            }
        }
    }
}
