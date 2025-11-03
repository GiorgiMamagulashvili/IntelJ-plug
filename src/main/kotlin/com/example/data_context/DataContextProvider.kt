package com.example.data_context

import com.intellij.openapi.actionSystem.DataContext
import org.koin.dsl.module

interface DataContextProvider {
    fun getDataContext(): DataContext

    fun setDataContext(dataContext: DataContext)
}

class DataContextProviderImpl : DataContextProvider {

    private lateinit var dataContext: DataContext

    override fun getDataContext(): DataContext {
        return dataContext
    }

    override fun setDataContext(dataContext: DataContext) {
        this.dataContext = dataContext
    }
}

val dataContextModule = module {
    single<DataContextProvider> { DataContextProviderImpl() }
}