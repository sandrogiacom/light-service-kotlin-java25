package com.giacom.pi.light.service

import org.springframework.scheduling.TaskScheduler
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler
import org.springframework.stereotype.Service
import java.io.IOException
import java.io.InputStream
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.ScheduledFuture

@Service
class LightService(
    private val scheduler: TaskScheduler,
    private val threadPoolTaskScheduler: ThreadPoolTaskScheduler
) {

    companion object {
        var schedules: MutableList<String> = mutableListOf()
    }

    private val tasks: MutableList<ScheduledFuture<*>> = mutableListOf()

    init {
        threadPoolTaskScheduler.setRemoveOnCancelPolicy(true)
    }

    fun schedule(start: Date, stop: Date) {
        schedules = mutableListOf()
        scheduleOn(start)
        scheduleOff(stop)
    }

    fun makeTheLightOn(): String {
        return executePython("light-on.py")
    }

    fun makeTheLightOff(): String {
        clearSchedules()
        return executePython("light-off.py")
    }

    fun cancelAllSchedule() {
        for (task in tasks) {
            task.cancel(true)
        }
        tasks.clear()
        clearSchedules()
    }

    private fun executePython(name: String): String {
        val processBuilder = ProcessBuilder("python", name)
        processBuilder.redirectErrorStream(true)
        return try {
            val process = processBuilder.start()
            val results = readProcessOutput(process.inputStream)
            println(results)
            results.toString()
        } catch (e: IOException) {
            println(e.message)
            Collections.emptyList<String>().toString()
        }
    }

    private fun scheduleOn(start: Date) {
        val schedule = scheduler.schedule(Runnable { makeTheLightOn() }, start)
        tasks.add(schedule)
        schedules.add(" [ON] " + truncateDateTime(start))
    }

    private fun scheduleOff(stop: Date) {
        val schedule = scheduler.schedule(Runnable { makeTheLightOff() }, stop)
        tasks.add(schedule)
        schedules.add("[OFF] " + truncateDateTime(stop))
    }

    private fun truncateDateTime(date: Date): String {
        return SimpleDateFormat("dd/MM/yyyy HH:mm").format(date)
    }

    private fun readProcessOutput(inputStream: InputStream): List<String> {
        return inputStream.bufferedReader().useLines { it.toList() }
    }

    fun getSchedules(): List<String> = schedules

    private fun clearSchedules() {
        schedules.clear()
    }
}