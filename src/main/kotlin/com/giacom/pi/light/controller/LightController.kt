package com.giacom.pi.light.controller

import com.giacom.pi.light.service.LightService
import java.util.Calendar
import java.util.Date
import java.util.TimeZone

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam

@Controller
class LightController(private val lightService: LightService) {

    @GetMapping("/lighton")
    fun makeTheLightOn(): String {
        lightService.makeTheLightOn()
        return "redirect:/"
    }

    @GetMapping("/lightoff")
    fun makeTheLightOff(): String {
        lightService.makeTheLightOff()
        return "redirect:/"
    }

    @PostMapping(value = ["/schedule"])
    fun scheduleOn(dto: FormDTO, @RequestParam(value = "action") action: String): String {
        when (action) {
            "schedule" -> {
                val calendarStart = Calendar.getInstance(TimeZone.getDefault())
                calendarStart.set(
                    dto.startDate!!.year,
                    dto.startDate!!.monthValue - 1,
                    dto.startDate!!.dayOfMonth,
                    dto.startTime!!.hour,
                    dto.startTime!!.minute
                )
                val dateStart: Date = calendarStart.time

                val calendarEnd = Calendar.getInstance(TimeZone.getDefault())
                calendarEnd.set(
                    dto.endDate!!.year,
                    dto.endDate!!.monthValue - 1,
                    dto.endDate!!.dayOfMonth,
                    dto.endTime!!.hour,
                    dto.endTime!!.minute
                )
                val dateEnd: Date = calendarEnd.time
                lightService.schedule(dateStart, dateEnd)
            }
            "cancel" -> lightService.cancelAllSchedule()
        }
        return "redirect:/"
    }
}
