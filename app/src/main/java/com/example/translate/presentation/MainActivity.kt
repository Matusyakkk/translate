package com.example.translate.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.translate.common.Constants.LanguageNameMap
import com.example.translate.presentation.ui.theme.TranslateTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TranslateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TranslatorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun TranslatorScreen(
    modifier: Modifier = Modifier,
    viewModel: TranslateViewModel = hiltViewModel()
) {

    val translatedText by viewModel.translatedText.collectAsState()
    val inputText by viewModel.inputText.collectAsState()

    val availableLanguages = remember { LanguageNameMap.keys.toList() }


    var sourceLang by remember { mutableStateOf("en") }
    var targetLang by remember { mutableStateOf("es") }

    var expandedSource by remember { mutableStateOf(false) }
    var expandedTarget by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("From:")
        Box {
            OutlinedTextField(
                value = LanguageNameMap[sourceLang] ?: sourceLang.uppercase(),
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null,
                        Modifier.clickable { expandedSource = true })
                }
            )
            DropdownMenu(
                expanded = expandedSource,
                onDismissRequest = { expandedSource = false }
            ) {
                availableLanguages.forEach { lang ->
                    DropdownMenuItem(
                        text = {
                            Text(LanguageNameMap[lang] ?: lang.uppercase())
                        },
                        onClick = {
                            sourceLang = lang
                            expandedSource = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = inputText,
            onValueChange = { viewModel.setInputText(it) },
            label = { Text("Enter text") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("To:")
        Box {
            OutlinedTextField(
                value = LanguageNameMap[targetLang] ?: targetLang.uppercase(),
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null,
                        Modifier.clickable { expandedTarget = true })
                }
            )
            DropdownMenu(
                expanded = expandedTarget,
                onDismissRequest = { expandedTarget = false }
            ) {
                availableLanguages.forEach { lang ->
                    DropdownMenuItem(
                        text = {
                            Text(LanguageNameMap[lang] ?: lang.uppercase())
                        },
                        onClick = {
                            targetLang = lang
                            expandedTarget = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = translatedText,
            onValueChange = {},
            label = { Text("Translated") },
            readOnly = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val langPair = "${sourceLang}|${targetLang}"
                viewModel.getTranslation(inputText, langPair)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Translate")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTranslatorScreen() {
    TranslatorScreen()
}

