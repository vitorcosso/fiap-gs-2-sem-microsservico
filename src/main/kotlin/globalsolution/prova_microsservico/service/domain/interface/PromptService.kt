package globalsolution.prova_microsservico.service.domain.`interface`

import globalsolution.prova_microsservico.service.domain.Prompt

interface PromptService {

    fun criarPrompt(prompt: Prompt): Prompt
    fun getAllPrompts(): List<Prompt>
    fun atualizarPrompt(prompt: Prompt): Prompt
    fun deletarPrompt(id: Long): Prompt
}