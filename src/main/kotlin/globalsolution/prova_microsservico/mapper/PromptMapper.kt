package globalsolution.prova_microsservico.mapper

import globalsolution.prova_microsservico.controller.dto.PromptDTO
import globalsolution.prova_microsservico.service.domain.Prompt

fun PromptDTO.toPromptEntity() = Prompt(
    id = this.id ?: null,
    version = this.version ?: 0,
    name = this.name ?: "Agente Padrão",
    description = this.description ?: "",
    openSourceModel = this.openSourceModel ?: "Agente Fiap"
)


fun Prompt.toPromptDTO() = PromptDTO(
    id = this.id ?: null,
    version = this.version ?: 0,
    name = this.name ?: "Agente Padrão",
    description = this.description ?: "",
    openSourceModel = this.openSourceModel ?: "Agente Fiap",
    firstAnswer = this.firstAnswer
)