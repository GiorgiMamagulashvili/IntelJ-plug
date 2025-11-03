package com.example.generatorplugin.base

import com.intellij.internal.statistic.eventLog.util.StringUtil
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.actionSystem.DataContext
import com.intellij.openapi.actionSystem.LangDataKeys
import com.intellij.openapi.roots.ProjectRootManager
import com.intellij.psi.PsiDirectory
import org.jetbrains.jps.model.java.JavaModuleSourceRootTypes

abstract class SourceFolderAction : AnAction() {
//    private val dataContextProvider = get(DataContextProvider::class)

    init {
        // koin init
        /*
        GlobalContext.getOrNull() ?: startKoin {
            modules(dataContextModule, fileGeneratorModule, generatorHelper)
        }
         */
    }

    abstract fun actionType(): SourceFolderType

    override fun update(e: AnActionEvent) {
        val dataContext = e.dataContext
        val presentation = e.presentation

//        val enabled = isAvailable(dataContext)
//        presentation.isVisible = enabled
//        presentation.isEnabled = enabled
//        dataContextProvider.initDataContext(dataContext)
    }

//    private fun isAvailable(dataContext: DataContext): Boolean {
//        val dirName = LangDataKeys.IDE_VIEW.getData(dataContext)?.orChooseDirectory?.name
//
//        return isJavaSourceFolder(dataContext) && dirName?.contains(
//            actionType().keyword,
//            ignoreCase = true
//        ) == true
//    }

//    private fun isJavaSourceFolder(dataContext: DataContext): Boolean {
//        val project = CommonDataKeys.PROJECT.getData(dataContext) ?: return false
//        val view = LangDataKeys.IDE_VIEW.getData(dataContext)
//        if (view == null || view.directories.isEmpty()) {
//            return false
//        }
//
//        val projectFileIndex = ProjectRootManager.getInstance(project).fileIndex
//        for (dir in view.directories) {
//            if (projectFileIndex.isUnderSourceRootOfType(
//                    dir.virtualFile,
//                    JavaModuleSourceRootTypes.SOURCES
//                ) && checkPackageExits(dir)
//            ) {
//                return true
//            }
//        }
//        return false
//    }

//    private fun checkPackageExits(directory: PsiDirectory): Boolean {
//        val pkg = JavaDirectoryService.getInstance().getPackage(directory) ?: return false
//        val name = pkg.qualifiedName
//        return StringUtil.isEmpty(name) || PsiNameHelper.getInstance(directory.project).isQualifiedName(name)
//    }

}

enum class SourceFolderType(val keyword: String) {
    Data(""),
    Feature("presentation"),
    Screen("screens")
}