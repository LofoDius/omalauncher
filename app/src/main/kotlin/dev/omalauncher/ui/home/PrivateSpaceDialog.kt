package dev.omalauncher.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.SecureFlagPolicy
import dev.omalauncher.R
import dev.omalauncher.apps.AndroidAppCatalog
import dev.omalauncher.theme.Palette
import dev.omalauncher.ui.BracketAction
import dev.omalauncher.ui.DialogFrame
import dev.omalauncher.ui.Mono
import dev.omalauncher.ui.TextSize

internal fun isPrivateSpaceQuery(query: String) = query.trim().equals("часс", ignoreCase = true)

@Composable
internal fun PrivateSpaceCell(modifier: Modifier, onClick: () -> Unit) {
    PrivateAppCell(stringResource(R.string.home_private_space), modifier, onClick) {
        IconBadge(52.dp) { LockIcon(Palette.accent, 32.dp) }
    }
}

@Composable
private fun PrivateAppCell(
    label: String,
    modifier: Modifier,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
) {
    Column(
        modifier.clickable(onClick = onClick).padding(horizontal = 4.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        icon()
        BasicText(
            label,
            style = Mono.copy(fontSize = TextSize.Small, textAlign = TextAlign.Center),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
internal fun PrivateSpaceDialog(
    catalog: AndroidAppCatalog,
    onDismiss: () -> Unit,
) {
    val space = catalog.privateSpace
    val apps = space?.apps
    DialogFrame(onDismiss, securePolicy = SecureFlagPolicy.SecureOn) {
        BasicText(stringResource(R.string.home_private_space), style = Mono.copy(fontSize = TextSize.Title))
        if (!apps.isNullOrEmpty()) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(76.dp),
                modifier = Modifier.fillMaxWidth().heightIn(max = 320.dp),
            ) {
                items(apps, key = { it.key }) { app ->
                    PrivateAppCell(app.label, Modifier.fillMaxWidth(), {
                        onDismiss()
                        catalog.open(app)
                    }) {
                        val icon = space?.icons?.get(app.key)
                        if (icon != null) {
                            Image(icon, null, Modifier.size(52.dp))
                        } else {
                            IconBadge(52.dp) { BasicText(app.label.take(2), style = Mono.copy(fontSize = TextSize.Title)) }
                        }
                    }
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
