package globalsolution.prova_microsservico.service.domain

import globalsolution.prova_microsservico.repository.PromptRepository
import globalsolution.prova_microsservico.service.domain.`interface`.PromptService
import org.springframework.stereotype.Service

@Service
class PromptServiceImpl(
    private val repository: PromptRepository
): PromptService {
    override fun criarPrompt(prompt: Prompt): Prompt {
        return repository.saveAndFlush(prompt)
    }

    override fun getAllPrompts(): List<Prompt> {
        return repository.findAll()
    }

    override fun atualizarPrompt(prompt: Prompt): Prompt {
        return repository.saveAndFlush(prompt)
    }

    override fun deletarPrompt(id: Long): Prompt {

        val entityDeleted = repository.findById(id)
        repository.deleteById(id)
        return entityDeleted.get()
    }

}