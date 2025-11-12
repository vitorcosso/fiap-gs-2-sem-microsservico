package globalsolution.prova_microsservico.service.domain

import globalsolution.prova_microsservico.repository.PromptRepository
import globalsolution.prova_microsservico.service.domain.`interface`.PromptService
import org.springframework.stereotype.Service
import java.util.Optional

@Service
class PromptServiceImpl(
    private val repository: PromptRepository
): PromptService {
    override fun criarPrompt(prompt: Prompt): Prompt {
        return runCatching {
            repository.saveAndFlush(prompt)
        }.onFailure {
            println("Error: error saving prompt - $prompt")
        }.getOrThrow()
    }

    override fun getAllPrompts(): List<Prompt> {
        return runCatching {
            repository.findAll()
        } .onFailure {
            println("Error: error on getting all prompts")
        }.getOrThrow()
    }

    override fun atualizarPrompt(prompt: Prompt): Prompt {
        return runCatching {
            repository.saveAndFlush(prompt)
        }.onFailure {
            println("Error: error on updating all prompts")
        }.getOrThrow()

    }

    override fun deletarPrompt(id: Long): Prompt {
        return runCatching {
            val entityDeleted = repository.findById(id)
            repository.deleteById(id)
            entityDeleted.get()
        }.onFailure {
            println("Error: error deleting prompt with id - $id")
        }.getOrThrow()
    }

}