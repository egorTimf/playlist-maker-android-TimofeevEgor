package ru.egortimf.playlistmaker.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ru.egortimf.playlistmaker.R

@Composable
internal fun SettingsScreen(
    darkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val offerUrl = stringResource(R.string.offer_url)
    val shareText = stringResource(R.string.share_text, offerUrl)
    val mailAddress = stringResource(R.string.developer_email)
    val mailSubject = stringResource(R.string.mail_subject)
    val mailBody = stringResource(R.string.mail_body)
    val unavailable = stringResource(R.string.external_app_unavailable)

    fun open(intent: Intent) {
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(context, unavailable, Toast.LENGTH_SHORT).show()
        }
    }

    Column {
        ScreenHeader(R.string.settings, onBack)
        Row(
            Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                stringResource(R.string.dark_theme),
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyLarge
            )
            Switch(checked = darkTheme, onCheckedChange = onThemeChanged)
        }
        MenuItem(stringResource(R.string.share_app), Icons.Default.Share, trailingIcon = true) {
            val share = Intent(Intent.ACTION_SEND).setType("text/plain")
                .putExtra(Intent.EXTRA_TEXT, shareText)
            open(Intent.createChooser(share, null))
        }
        MenuItem(stringResource(R.string.email_developers), Icons.Default.SupportAgent, trailingIcon = true) {
            val uri = Uri.parse(
                "mailto:" + Uri.encode(mailAddress, "@") +
                    "?subject=" + Uri.encode(mailSubject) + "&body=" + Uri.encode(mailBody)
            )
            open(Intent(Intent.ACTION_SENDTO, uri))
        }
        MenuItem(stringResource(R.string.user_agreement), Icons.Default.Description, trailingIcon = true) {
            open(Intent(Intent.ACTION_VIEW, Uri.parse(offerUrl)))
        }
    }
}
