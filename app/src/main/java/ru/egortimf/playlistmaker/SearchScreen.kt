package ru.egortimf.playlistmaker

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

@Composable
internal fun SearchScreen(onBack: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    Column {
        ScreenHeader(R.string.search, onBack)
        SearchInput(query, onQueryChanged = { query = it }, onSearch = {})
    }
}

@Composable
internal fun SearchInput(query: String, onQueryChanged: (String) -> Unit, onSearch: () -> Unit) {
    val focusManager = LocalFocusManager.current
    val colors = MaterialTheme.colorScheme
    val label = stringResource(R.string.search)
    BasicTextField(
        value = query,
        onValueChange = onQueryChanged,
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.onSurface),
        cursorBrush = SolidColor(colors.primary),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = {
            focusManager.clearFocus()
            onSearch()
        }),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
    ) { innerTextField ->
        Row(
            modifier = Modifier.fillMaxWidth().height(48.dp)
                .background(colors.outlineVariant, RoundedCornerShape(8.dp)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onSearch) {
                Icon(Icons.Default.Search, label, Modifier.size(20.dp), tint = colors.onSurface)
            }
            androidx.compose.foundation.layout.Box(Modifier.weight(1f)) {
                if (query.isEmpty()) {
                    Text(label, color = colors.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                }
                innerTextField()
            }
            if (query.isNotEmpty()) {
                IconButton(onClick = {
                    onQueryChanged("")
                    focusManager.clearFocus()
                }) {
                    Icon(Icons.Default.Clear, stringResource(R.string.clear_search), tint = colors.onSurface)
                }
            }
        }
    }
}
