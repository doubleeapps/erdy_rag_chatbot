package org.mitrais

import org.mitrais.Processor.ChatbotProcessor
import org.mitrais.Repository.ModelRepository
import org.mitrais.Service.ModelService
import org.mitrais.UI.CLI

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val repository = ModelRepository()
    val service = ModelService(repository)
    val processor = ChatbotProcessor(service)

    val cli = CLI(processor)
    cli.start()
}