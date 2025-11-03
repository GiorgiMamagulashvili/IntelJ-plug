package com.example.generatorplugin.base

import com.example.data_context.DataContextProvider
import com.example.data_context.DataContextProviderImpl
import com.example.data_context.dataContextModule
import com.example.generator.fileGeneratorModule
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.DataContext
import com.intellij.openapi.actionSystem.LangDataKeys
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin
import org.koin.java.KoinJavaComponent

abstract class NewModuleAction : AnAction() {

    private val dataContextProvider = KoinJavaComponent.get<DataContextProvider>(DataContextProviderImpl::class.java)

    init {
        // koin init
        GlobalContext.getOrNull() ?: startKoin {
            modules(dataContextModule, fileGeneratorModule, fileGeneratorModule)
        }

    }

    override fun update(e: AnActionEvent) {
        val dataContext = e.dataContext
        val presentation = e.presentation

        presentation.isEnabledAndVisible = true
        dataContextProvider.setDataContext(dataContext)
    }

    private fun isAvailable(dataContext: DataContext): Boolean {
        return LangDataKeys.IDE_VIEW.getData(dataContext)?.orChooseDirectory?.name?.contains(
            SPACE_FEATURE_MODULE_NAME,
            ignoreCase = false
        ) == true
    }
}