package globalsolution.prova_microsservico.repository

import globalsolution.prova_microsservico.service.domain.Prompt
import org.springframework.data.jpa.repository.JpaRepository

interface PromptRepository: JpaRepository<Prompt, Long> {
}