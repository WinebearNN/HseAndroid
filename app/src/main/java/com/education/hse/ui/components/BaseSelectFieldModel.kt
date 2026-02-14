package com.education.hse.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BaseSelectFieldModel(
      modifier: Modifier = Modifier,
      value: String,
      isSelected: Boolean = false,
      onSelectedChanged: () -> Unit = {}
) {

      Box(
            modifier = modifier
      ) {

            Row(
                  modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable(
                              onClick = {
                                    onSelectedChanged()
                              }
                        ),
                  verticalAlignment = Alignment.CenterVertically
            ) {
                  RadioButton(
                        selected = isSelected,
                        onClick = null
                  )
                  Text(
                        text = value,
                        style = MaterialTheme.typography.bodyLarge
                  )
            }
      }
}

@Preview(
      showBackground = true,
)
@Composable
private fun PreviewBaseSelectFieldModel() {
      BaseSelectFieldModel(
            value = "Нижний Новгород",
            isSelected = false,
      )
}

