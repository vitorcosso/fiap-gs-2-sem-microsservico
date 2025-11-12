package globalsolution.prova_microsservico.service.domain

import jakarta.persistence.Entity
import jakarta.persistence.Table


@Entity
@Table(name = "PROMPT")
data class Prompt(

    val id: Long?,
    val version: Long = 0,
    val name: String,
    val description: String,
    val openSourceModel: String?, // GPT, GEMINI, DEEPSEEK...
    val firstAnswer: String = "Seja bem vindo! O que posso ajudar?"

)
