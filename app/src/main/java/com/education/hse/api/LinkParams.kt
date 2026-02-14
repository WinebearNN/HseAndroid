package com.education.hse.api


enum class CityLinkParams(
      val path: String,
      val value: String,
) {
      MOSCOW("moscow-4368/", "Москва"),
      NIZ_NOVGOROD("nizhny-novgorod-4355/", "Нижний Новгород"),
      KAZAN("kazan-4364/", "Казань"),
      SAINT_PETER("sankt-peterburg-4079/", "Санкт-Петербург"),
      CHELYABINSK("chelyabinsk-4565/", "Челябинск"),
      KHABAROVSK("khabarovsk-4862/", "Хабаровск");

      companion object {
            fun getAllValues(): Set<String> {
                  val list = mutableSetOf<String>()
                  CityLinkParams.entries.forEach { city ->
                        list.add(city.value)
                  }
                  return list
            }

            fun getByValue(value: String): CityLinkParams? {
                  var city: CityLinkParams? = null
                  CityLinkParams.entries.forEach {
                        if (it.value == value) {
                              city = it
                              return@forEach
                        }
                  }
                  return city
            }
      }
}

enum class PeriodLinkParams(
      val path: String,
      val value: String,
) {
      THREE_DAYS("3-days/", "На 3 дня"),
      TOMORROW("tomorrow/", "На завтра"),
      WEEKEND("weekend/", "На выходные"),
      TWO_WEEKS("2-weeks/", "На 2 недели"),
      TEN_DAYS("10-days/", "На 10 дней"),
      MONTH("month/", "На месяц");

      companion object {
            fun getAllValues(): Set<String> {
                  val periods = mutableSetOf<String>()
                  PeriodLinkParams.entries.forEach { period ->
                        periods.add(period.value)
                  }
                  return periods
            }

            fun getByValue(value: String): PeriodLinkParams? {
                  var period: PeriodLinkParams? = null
                  PeriodLinkParams.entries.forEach {
                        if (it.value == value) {
                              period = it
                              return@forEach
                        }
                  }
                  return period
            }
      }
}

const val BASE_URL = "https://www.gismeteo.ru/weather-"
