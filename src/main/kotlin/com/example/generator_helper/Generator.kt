package com.example.generator_helper

import com.google.common.io.CharStreams
import com.intellij.psi.PsiFile
import groovyjarjarantlr4.runtime.CharStream
import io.ktor.utils.io.errors.IOException
import org.apache.commons.lang3.text.StrSubstitutor
import org.apache.oro.text.regex.StringSubstitution
import java.io.InputStreamReader
import kotlin.toString

abstract class Generator(
    private val templatePath: String
) {
    abstract val fileName: String
    protected val templateValuesMap = mutableMapOf<String, String>()

    private lateinit var template: String

    init {
        try {
            val resourceAsStream = Generator::class.java.classLoader.getResourceAsStream(templatePath)
            template = CharStreams.toString(InputStreamReader(resourceAsStream!!, Charsets.UTF_8))
        } catch (e: IOException) {
            throw e
        } catch (e: Exception) {
            throw e
        }
    }

    fun generate(): String {
        val stringSubtitutor = StrSubstitutor(templateValuesMap)
        val newFile = stringSubtitutor.replace(template)
        println("NEW FILE: $newFile")
        return newFile
    }
}