package com.giacom.pi.light.controller

import com.giacom.pi.light.service.LightService
import java.time.LocalDate
import java.time.LocalTime

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping

@Controller
class IndexController(private val lightService: LightService) {

    @GetMapping
    fun index(model: Model): String {
        val dt = LocalDate.now()
        val dto = FormDTO()
        dto.startDate = dt.plusDays(1)
        dto.endDate = dt.plusDays(1)
        dto.startTime = LocalTime.of(0, 30)
        dto.endTime = LocalTime.of(5, 0)
        dto.schedules = lightService.getSchedules()
        model.addAttribute("dto", dto)
        return "index"
    }
}
