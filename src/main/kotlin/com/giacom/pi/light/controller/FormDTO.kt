package com.giacom.pi.light.controller

import java.time.LocalDate
import java.time.LocalTime

data class FormDTO(
    var startDate: LocalDate? = null,
    var endDate: LocalDate? = null,
    var startTime: LocalTime? = null,
    var endTime: LocalTime? = null,
    var schedules: List<String>? = null
)
