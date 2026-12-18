package com.ianisraelmanalo.materiallll.ui.components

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
import com.ianisraelmanalo.materiallll.ui.theme.AppTheme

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
                KitTextField(value = "Juan", onValueChange = {}, label = "Normal")
                KitTextField(
                    value = "Invalid input",
                    onValueChange = {},
                    label = "With Error",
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
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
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
                    title = "Collapsed Card",
                    subtitle = "Tap to expand",
                    expanded = false,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Pending) }
                ) {
                    Text("Details text here")
                }
                KitCard(
                    title = "Expanded Card",
                    subtitle = "Expanded state",
                    expanded = true,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Active) }
                ) {
                    Text("Details text shown here")
                }
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitRatingBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitRatingBar(
                rating = 3,
                onRatingChange = {},
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
