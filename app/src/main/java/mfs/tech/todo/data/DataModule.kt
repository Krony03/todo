package mfs.tech.todo.data

import org.koin.dsl.module

val DataModule = module {
    single<Database> { PseudoDatabase() }
}