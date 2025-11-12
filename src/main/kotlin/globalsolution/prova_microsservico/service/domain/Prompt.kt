package globalsolution.prova_microsservico.service.domain

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table


@Entity
@Table(name = "PROMPT")
data class Prompt(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    val id: Long?,
    @Column(name = "VERSION")
    val version: Long = 0,
    @Column(name= "NAME")
    val name: String,
    @Column(name = "DESCRIPTION")
    val description: String,
    @Column(name = "OPEN_SOURCE_MODEL")
    val openSourceModel: String?, // GPT, GEMINI, DEEPSEEK...
    @Column(name = "FIRST_ANSWER")
    val firstAnswer: String = "Seja bem vindo! O que posso ajudar?"

)
