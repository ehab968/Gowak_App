package com.example.gowakapp.presentation.setting.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gowakapp.R
import com.example.gowakapp.core.components.AppCustomBox

@Composable
fun LanguageBox(
    englishSelected: Boolean,
    arabicSelected: Boolean,
    onEnglishClick: () -> Unit,
    onArabicClick: () -> Unit
) {
    AppCustomBox(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(Modifier.padding(bottom = 8.dp)) {
            BoxTitle(boxTitle = "Language", iconId = R.drawable.ic_language)
            Column(horizontalAlignment = Alignment.Start) {
                RadioButtonItem(
                    text = "English",
                    selected = englishSelected,
                    onClick = onEnglishClick
                )

                RadioButtonItem(
                    text = "Arabic",
                    selected = arabicSelected,
                    onClick = onArabicClick
                )
            }
        }
    }
}