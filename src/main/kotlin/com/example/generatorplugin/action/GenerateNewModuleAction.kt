package com.example.generatorplugin.action

import com.example.generator.Directory
import com.example.generator.DirectoryBuilder
import com.example.generator.FileGenerator
import com.example.generatorplugin.base.NewModuleAction
import com.example.generatorplugin.dialog.ModuleConfigurationDialog
import com.intellij.openapi.actionSystem.ActionUpdateThread
import com.intellij.openapi.actionSystem.AnActionEvent
import org.koin.java.KoinJavaComponent.get

class GenerateNewModuleAction : NewModuleAction(), ModuleConfigurationDialog.Listener {

    private lateinit var event: AnActionEvent

    private val fileGenerator: FileGenerator
        get() = get(FileGenerator::class.java)

    override fun getActionUpdateThread(): ActionUpdateThread {
        return ActionUpdateThread.BGT
    }

    override fun actionPerformed(e: AnActionEvent) {
        event = e
        ModuleConfigurationDialog(this).show()
    }

    override fun invoke(moduleName: String) {
        fileGenerator.generate()
    }

}