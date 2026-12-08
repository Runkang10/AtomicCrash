package io.github.runkang10.atomicCrash.services

import io.github.runkang10.atomicCrash.AtomicCrashAPI
import io.github.runkang10.atomicCrash.version.NMS_1_21_4
import io.github.runkang10.atomicCrash.version.NMS_26
import io.github.runkang10.atomicCrash.version.NMS_26_3
import io.github.runkang10.atomicCrash.version.NMS_26_4
import io.github.runkang10.compactmono.services.ColoredLogger
import org.bukkit.Bukkit

object AtomicCrashLoader {
    fun load(logger: ColoredLogger) {
        val versions = listOf(NMS_1_21_4, NMS_26, NMS_26_3, NMS_26_4)

        val serverVersion = Bukkit.getMinecraftVersion()
        val version = versions.find { it.supportedVersion.contains(serverVersion) }
        if (version == null) {
            logger.error("Could not find supported version for $serverVersion!")
            logger.error("Supported versions: ${versions.flatMap { it.supportedVersion }}")
            return
        }

        AtomicCrashAPI.set(version.new())
    }

    fun unload() {
        AtomicCrashAPI.set(null)
    }
}