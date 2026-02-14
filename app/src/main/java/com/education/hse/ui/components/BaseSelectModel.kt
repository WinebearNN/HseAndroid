package com.education.hse.ui.components

import android.os.Parcelable
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.parcelize.Parcelize

@Composable
fun BaseSelectModel(
      modifier: Modifier = Modifier,
      list: List<String>,
      onSelectedValueChanged: (String) -> Unit = {},
) {

      var state: BaseSelectModelState by rememberSaveable {
            mutableStateOf(
                  BaseSelectModelState(
                        selectedValue = null //first init
                  )
            )
      }


      Column(
            modifier = modifier
      ) {
            repeat(list.size) { number ->
                  val item = list[number]
                  BaseSelectFieldModel(
                        value = item,
                        isSelected = item == state.selectedValue,
                        onSelectedChanged = {
                              state = state.copy(selectedValue = item)
                              onSelectedValueChanged(item)
                        }
                  )
            }
      }
}


@Parcelize
private data class BaseSelectModelState(
      val selectedValue: String? = null,
) : Parcelable

@Preview(
      showBackground = true,
)
@Composable
private fun PreviewBaseSelectModel() {
      BaseSelectModel(
            list = listOf(
                  "Нижний Новгород",
                  "Москва",
                  "Казань",
                  "Дзержинск"
            )
      )
}