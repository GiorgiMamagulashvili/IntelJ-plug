package com.example.generators.example_class

import com.example.generator_helper.Generator

class ExampleClassGenerator : Generator(
    "/resources/templates/ExampleClass.kt",
) {
    override val fileName: String
        get() = "ExampleClass.kt"

}