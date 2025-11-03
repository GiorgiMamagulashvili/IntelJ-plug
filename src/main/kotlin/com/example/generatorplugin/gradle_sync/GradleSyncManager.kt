package com.example.generatorplugin.gradle_sync

import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.openapi.actionSystem.AnActionEvent

object GradleSyncManager {

    fun syncGradle(event: AnActionEvent) {
        val am = ActionManager.getInstance()
        val sync = am.getAction("Android.SyncProject")
        sync.actionPerformed(event)
    }
}