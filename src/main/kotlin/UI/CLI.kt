package org.mitrais.UI

import org.mitrais.Processor.ChatbotProcessor

class CLI(private val processor: ChatbotProcessor) {

    fun start(){
        println("🤖 Chatbot started! Type your message ('exit' to quit)\n")
        while (true) {
            print("You: ")
            val input = readlnOrNull() ?: break
            if (input.equals("exit", true)) break

            val reply = processor.processChatRequestUsingCLI(input)
            println("Bot: $reply\n")
        }
    }
}