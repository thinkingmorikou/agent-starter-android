package io.livekit.android.example.voiceassistant.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import io.livekit.android.example.voiceassistant.hardcodedToken
import io.livekit.android.example.voiceassistant.hardcodedUrl
import io.livekit.android.example.voiceassistant.homepageAgentEndpoint
import io.livekit.android.example.voiceassistant.tokenServerId
import io.livekit.android.example.voiceassistant.ui.theme.Blue500
import kotlinx.serialization.Serializable

@Serializable
object ConnectRoute

@Composable
fun ConnectScreen(
    navigateToVoiceAssistant: (VoiceAssistantRoute) -> Unit
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        var isConnecting by remember { mutableStateOf(false) }
        // This screen can stay composed if the call fails during the transition, so reset on return.
        LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { isConnecting = false }

        val buttonColors = ButtonDefaults.buttonColors(
            containerColor = Blue500,
            contentColor = Color.White
        )
        Button(
            colors = buttonColors,
            shape = RoundedCornerShape(20),
            onClick = {
                isConnecting = true
                // Token source details from TokenExt.kt
                val route = VoiceAssistantRoute(
                    tokenServerId = tokenServerId,
                    hardcodedUrl = hardcodedUrl,
                    hardcodedToken = hardcodedToken,
                    homepageAgentEndpoint = homepageAgentEndpoint
                )
                navigateToVoiceAssistant(route)
            }
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                if (isConnecting) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White,
                        trackColor = Color.Gray,
                    )
                } else {
                    Icon(Icons.Default.Call, contentDescription = null)
                }
                Spacer(Modifier.size(8.dp))
                Text(
                    text = if (isConnecting) "CONNECTING" else "CALL",
                    style = TextStyle(
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 2.sp,
                    )
                )
            }
        }
    }
}