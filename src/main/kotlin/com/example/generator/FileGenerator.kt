package com.example.generator

import com.example.data_context.DataContextProvider
import com.example.generator_helper.Generator
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.actionSystem.DataContext
import com.intellij.openapi.actionSystem.LangDataKeys
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.command.CommandProcessor
import com.intellij.openapi.fileTypes.PlainTextLanguage
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.psi.PsiDirectory
import com.intellij.psi.PsiFileFactory
import com.intellij.psi.PsiManager
import org.koin.dsl.module


interface FileGenerator {
    fun generate(vararg directory: Directory)
    fun generateModule(vararg directory: Directory)
    fun generateForModule(vararg directory: Directory)
}

class FileGeneratorImpl(
    private val dataContextProvider: DataContextProvider
) : FileGenerator {
    private val dataContext: DataContext
        get() = dataContextProvider.getDataContext()

    private val project: Project
        get() = CommonDataKeys.PROJECT.getData(dataContext)!!

    private val virtualFile: VirtualFile
        get() = CommonDataKeys.VIRTUAL_FILE.getData(dataContext)!!

    private val currentDirectory: PsiDirectory
        get() = LangDataKeys.IDE_VIEW.getData(dataContext)?.orChooseDirectory!!


    override fun generate(vararg directory: Directory) {
        ApplicationManager.getApplication()
            .runWriteAction {
                CommandProcessor.getInstance()
                    .executeCommand(
                        project,
                        {
                            directory.forEach {
                                createInternal(it, currentDirectory)
                            }
                        },
                        "Generate Classes",
                        null
                    )
            }
    }

    override fun generateModule(vararg directory: Directory) {
        val module = LangDataKeys.MODULE.getData(dataContext)!!
        val project = module.project
        val moduleName = module.name.split(".").last()
        val virtualFile = project.baseDir
        val psiDirectory = PsiManager.getInstance(project).findDirectory(virtualFile)!!

        ApplicationManager.getApplication().runWriteAction {
            CommandProcessor.getInstance().executeCommand(
                project, {
                    directory.forEach {
                        createInternal(it, currentDirectory)
                    }
                },
                "Generate Classes", null
            )
        }
    }

    override fun generateForModule(vararg directory: Directory) {
        ApplicationManager.getApplication().runWriteAction {
            CommandProcessor.getInstance().executeCommand(
                project, {
                    directory.forEach {
                        createInternal(it, getModuleDirectory(currentDirectory))
                    }
                },
                "Generate Classes", null
            )
        }
    }

    private fun createInternal(directory: Directory, parent: PsiDirectory) {
        val dir = directory.name?.let {
            parent.findSubdirectory(it) ?: parent.createSubdirectory(it)
        } ?: parent

        directory.directories?.let {
            it.forEach { createInternal(it, dir) }
        }

        directory.generators.forEach {
            createSourceFiles(it, dir)
        }
    }

    private fun createSourceFiles(
        generator: Generator,
        psiDirectory: PsiDirectory
    ) {
        PsiFileFactory.getInstance(project)
            .createFileFromText(
                generator.fileName,
                PlainTextLanguage.INSTANCE,
                generator.generate()
            ).also {
                psiDirectory.add(it)
            }
    }

    private fun getModuleDirectory(currentDirectory: PsiDirectory): PsiDirectory {
        return currentDirectory.takeIf { it.children.size == 1 }?.subdirectories?.first() ?: getModuleDirectory(
            currentDirectory.parent!!
        )
    }
}

val fileGeneratorModule = module {
    single<FileGenerator> { FileGeneratorImpl(get()) }
}