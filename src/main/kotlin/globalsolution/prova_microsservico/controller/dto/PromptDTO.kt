package globalsolution.prova_microsservico.controller.dto

data class PromptDTO(
    val id: Long?,
    val version: Long?,
    val name: String?,
    val description: String?,
    val openSourceModel: String?,
    val firstAnswer: String? = null
)

