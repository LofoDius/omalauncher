package dev.omalauncher.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.SecureFlagPolicy
import dev.omalauncher.R
import dev.omalauncher.apps.AndroidAppCatalog
import dev.omalauncher.theme.Palette
import dev.omalauncher.ui.BracketAction
import dev.omalauncher.ui.DialogFrame
import dev.omalauncher.ui.Mono
import dev.omalauncher.ui.TextSize

@Composable
internal fun PrivateSpaceDialog(
    catalog: AndroidAppCatalog,
    onDismiss: () -> Unit,
) {
    val apps = catalog.privateSpace?.apps
    DialogFrame(onDismiss, securePolicy = SecureFlagPolicy.SecureOn) {
        BasicText(stringResource(R.string.home_private_space), style = Mono.copy(fontSize = TextSize.Title))
        if (!apps.isNullOrEmpty()) {
            LazyColumn(Modifier.heightIn(max = 320.dp)) {
                items(apps, key = { it.key }) { app ->
                    BasicText(
                        app.label,
                        Modifier
                            .fillMaxWidth()
                            .clickable {
                                onDismiss()
                                catalog.open(app)
                            }.padding(vertical = 12.dp),
                        style = Mono,
                    )
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            BracketAction(stringResource(R.string.files_cancel), Palette.muted, onClick = onDismiss)
            if (apps != null) {
                BracketAction(stringResource(R.string.home_private_space_lock), Palette.accent) {
                    catalog.lockPrivateSpace()
                    onDismiss()
                }
            }
        }
    }
}
