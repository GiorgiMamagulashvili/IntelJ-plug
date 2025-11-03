package com.example.generator_helper

import com.example.data_context.DataContextProvider
import com.intellij.openapi.actionSystem.DataContext
import com.intellij.openapi.actionSystem.LangDataKeys
import com.intellij.psi.PsiDirectory
import com.intellij.psi.JavaDirectoryService
import org.koin.dsl.module

interface GeneratorHelper {
    fun getModulePath(): String
    fun getPackagePath(packageName: String): String
    fun getParentPackagePath(): String
    fun getModuleName(): String
}

class GeneratorHelperImpl(
    private val dataContextProvider: DataContextProvider
) : GeneratorHelper {

    private val dataContext: DataContext
        get() = dataContextProvider.getDataContext()


    private val currentDir: PsiDirectory
        get() = LangDataKeys.IDE_VIEW.getData(dataContext)!!.orChooseDirectory!!

    override fun getModulePath(): String {
        val dir = checkNotNull(
            JavaDirectoryService.getInstance().getPackage(getModuleDirectory(currentDir))
        )

        return dir.qualifiedName
    }

    override fun getPackagePath(packageName: String): String {
        return "${getParentPackagePath()}.${packageName}"
    }

    override fun getParentPackagePath(): String {
        val dir = checkNotNull(
            JavaDirectoryService.getInstance().getPackage(currentDir)
        )
        return dir.qualifiedName
    }

    override fun getModuleName(): String {
        return checkNotNull(LangDataKeys.MODULE.getData(dataContext)?.name?.split(".")?.last())
    }

    private fun getModuleDirectory(currentDir: PsiDirectory): PsiDirectory {
        return currentDir.takeIf { it.children.size == 1 }?.subdirectories?.first()
            ?: getModuleDirectory(currentDir.parent!!)
    }
}

val generatorHelperModule = module {
    single<GeneratorHelper> { GeneratorHelperImpl(get()) }
}