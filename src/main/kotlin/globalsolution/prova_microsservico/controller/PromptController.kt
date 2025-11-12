package globalsolution.prova_microsservico.controller

import globalsolution.prova_microsservico.controller.dto.PromptDTO
import globalsolution.prova_microsservico.mapper.toPromptDTO
import globalsolution.prova_microsservico.mapper.toPromptEntity
import globalsolution.prova_microsservico.service.domain.Prompt
import globalsolution.prova_microsservico.service.domain.`interface`.PromptService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/prompt")
class PromptController(
    private val service: PromptService
) {



    @GetMapping
    fun getAllPrompts(): List<PromptDTO>{
            return service.getAllPrompts().map {
                it.toPromptDTO()
            }
    }


    @PutMapping
    fun atualizarPrompts(
        @RequestBody body: PromptDTO
    ): PromptDTO{
        return service.atualizarPrompt(
            body.toPromptEntity()
        ).toPromptDTO()
    }


    @DeleteMapping("/{id}")
    fun deletePrompts(
        @PathVariable id: Long
    ): PromptDTO{
        return service.deletarPrompt(id).toPromptDTO()
    }

    @PostMapping
    fun criarPrompt(
        @RequestBody body: PromptDTO
    ): PromptDTO{
        return service.criarPrompt(
            body.toPromptEntity()
        ).toPromptDTO()
    }

}