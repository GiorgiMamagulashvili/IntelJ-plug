package com.example.generatorplugin.dialog

import com.intellij.openapi.ui.DialogWrapper
import com.intellij.ui.components.JBTextField
import com.intellij.ui.dsl.builder.panel
import javax.swing.JComponent
import javax.swing.JTextField

class ModuleConfigurationDialog(val listener: Listener) : DialogWrapper(null) {

    private var inputField = JBTextField()

    override fun init() {
        title = "New Module"
        isModal = false
        isResizable = false

        init()
    }

    override fun createCenterPanel(): JComponent? {
        return panel {
            row {
                inputField = textField().component
                inputField.emptyText.text = "Name"
            }
        }
    }

    override fun doOKAction() {
        listener.invoke(inputField.text)
        super.doOKAction()
    }

    interface Listener {
        operator fun invoke(moduleName: String)
    }
}