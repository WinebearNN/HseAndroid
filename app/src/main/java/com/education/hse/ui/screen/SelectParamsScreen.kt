package com.education.hse.ui.screen

import android.os.Parcelable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.education.hse.api.BASE_URL
import com.education.hse.api.CityLinkParams
import com.education.hse.api.PeriodLinkParams
import com.education.hse.navigation.WebRouter
import com.education.hse.ui.components.BaseSelectModel
import kotlinx.parcelize.Parcelize

@Composable
fun SelectParamsScreen(
      navController: NavController,
) {

      val lazyColumnState = rememberLazyListState()
      var state by rememberSaveable { mutableStateOf(SelectScreenState()) }

      val context = LocalContext.current

      val webRouter by remember {
            mutableStateOf(
                  WebRouter(
                        context = context,
                        navController = navController,
                  )
            )
      }



      LazyColumn(
            state = lazyColumnState,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
            contentPadding = PaddingValues(vertical = 60.dp)
      ) {


            item {
                  BaseSelectModel(
                        modifier = Modifier.padding(vertical = 50.dp),
                        list = CityLinkParams.getAllValues().toList(),
                        onSelectedValueChanged = {
                              state = state.copy(
                                    selectedCity = CityLinkParams.getByValue(it)
                              )
                        }
                  )
            }

            item {
                  BaseSelectModel(
                        list = PeriodLinkParams.getAllValues().toList(),
                        onSelectedValueChanged = {
                              state = state.copy(
                                    selectedPeriod = PeriodLinkParams.getByValue(it)
                              )
                        }
                  )
            }

            item {

                  Button(
                        modifier = Modifier
                              .padding(top = 24.dp)
                              .height(64.dp)
                              .wrapContentWidth(),
                        enabled = ((state.selectedCity != null)
                                      && (state.selectedPeriod != null)),
                        shape = RoundedCornerShape(15.dp),
                        colors = ButtonDefaults.buttonColors(
                              containerColor = Color.Blue,
                              contentColor = Color.White,

                              disabledContainerColor = Color.Gray
                        ),

                        onClick = {
                              webRouter.navigate(
                                    state.getLink(),
                              )
                        }
                  ) {
                        Text(
                              text = "Перейти в браузер",
                        )
                  }
            }

      }
}

@Parcelize
private data class SelectScreenState(
      val selectedCity: CityLinkParams? = null,
      val selectedPeriod: PeriodLinkParams? = null,
) : Parcelable {
      fun getLink(): String {
            return BASE_URL + selectedCity?.path + selectedPeriod?.path
      }
}

