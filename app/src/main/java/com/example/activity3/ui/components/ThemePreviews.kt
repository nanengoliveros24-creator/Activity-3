package com.example.activity3.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.activity3.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitTextField(value = "Juan", onValueChange = {}, label = "Your name")
                KitTextField(
                    value = "This text is far too long for input",
                    onValueChange = {},
                    label = "Your name",
                    errorMessage = "Maximum 20 characters"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(status = Status.Pending)
                StatusChip(status = Status.Active)
                StatusChip(status = Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitCard(
                    title = "Lab 2-D (Collapsed)",
                    subtitle = "Tap to see details",
                    expanded = false,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Pending) }
                ) {
                    Text("Hidden details")
                }
                KitCard(
                    title = "Lab 2-D (Expanded)",
                    subtitle = "Tap to see details",
                    expanded = true,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Done) }
                ) {
                    Text("Expanded details reading from MaterialTheme.")
                }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitSearchBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitSearchBar(query = "", onQueryChange = {})
                KitSearchBar(query = "Jetpack Compose", onQueryChange = {})
            }
        }
    }
}
