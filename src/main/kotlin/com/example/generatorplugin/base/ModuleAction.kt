package com.example.generatorplugin.base

import com.example.data_context.DataContextProvider
import com.example.data_context.DataContextProviderImpl
import com.intellij.ide.DataManager
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.actionSystem.DataContext
import com.intellij.openapi.actionSystem.LangDataKeys
import com.intellij.openapi.module.Module
import com.intellij.openapi.module.ModuleUtilCore
import com.intellij.openapi.roots.ModuleRootManager
import org.koin.java.KoinJavaComponent
import org.koin.java.KoinJavaComponent.get

const val SPACE_FEATURE_MODULE_NAME = "space-features"


abstract class ModuleAction : AnAction() {
    private val dataContextProvider = get<DataContextProvider>(DataContextProviderImpl::class.java)

//    init {
//        // koin init
//        /*
//        GlobalContext.getOrNull() ?: startKoin {
//            modules(dataContextModule, fileGeneratorModule, generatorHelper)
//        }
//         */
//    }

    override fun update(e: AnActionEvent) {
        val dataContext = e.dataContext
        val presentation = e.presentation

        presentation.isEnabledAndVisible = true
//        presentation.isEnabledAndVisible = isAvailable(dataContext)
        dataContextProvider.setDataContext(dataContext)
    }

//    private fun isAvailable(dataContext: DataContext): Boolean {
//        val project = CommonDataKeys.PROJECT.getData(dataContext) ?: return false
//        val virtualFile = CommonDataKeys.VIRTUAL_FILE.getData(dataContext) ?: return false
//        val currentDirectory = LangDataKeys.IDE_VIEW.getData(dataContext)!!.orChooseDirectory ?: return false
//        val module = ModuleUtilCore.findModuleForFile(virtualFile, project)
//        val modulePath = module?.let { getModulePath(it) }
//        return virtualFile.path == modulePath && !currentDirectory.name.contains(
//            SPACE_FEATURE_MODULE_NAME,
//            ignoreCase = true
//        )
//    }

    private fun getModulePath(module: Module): String? {
        val contentRoot = ModuleRootManager.getInstance(module).contentRoots
        if (contentRoot.isEmpty()) {
            return null
        }
        return contentRoot.first().path
    }
}