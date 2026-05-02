package com.giacom.pi.light.schedule

import com.giacom.pi.light.controller.FormDTO
import com.giacom.pi.light.service.LightService
import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.scheduling.annotation.Scheduled
import java.time.LocalDate
import java.time.LocalTime
import java.util.Calendar
import java.util.Date
import java.util.TimeZone

@Configuration
@EnableScheduling
class LightSchedule(private val lightService: LightService) {

    //1000*60*60*24
    @Scheduled(fixedRate = 86400000, initialDelay = 5000)
    fun executeTask() {
        println("**********  executeTask ************")
        val dt = LocalDate.now()
        val dto = FormDTO()
        dto.startDate = dt.plusDays(1)
        dto.endDate = dt.plusDays(1)
        dto.startTime = LocalTime.of(0, 30)
        dto.endTime = LocalTime.of(5, 0)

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
}