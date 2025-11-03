package com.example.generator

import com.example.generator_helper.Generator

data class Directory(
    val name: String?,
    val directories: List<Directory>?,
    val generators: List<Generator>
)

@DslMarker
annotation class DirectoryDsl

@DirectoryDsl
class DirectoryBuilder(initialName: String? = null) {
    private var name: String? = initialName
    private var directories = mutableListOf<Directory>()
    private var generators = mutableListOf<Generator>()

    fun directory(name: String?, block: DirectoryBuilder.() -> Unit) {
        directories.add(DirectoryBuilder(name).apply(block).build())
    }

    fun addGenerator(generator: Generator) {
        generators.add(generator)
    }

    fun build(): Directory = Directory(name = name, directories = directories, generators = generators)
}

fun directory(name: String? = null, block: DirectoryBuilder.() -> Unit) = DirectoryBuilder(name).apply(block).build()