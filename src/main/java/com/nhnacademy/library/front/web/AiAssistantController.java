package com.nhnacademy.library.front.web;

import com.nhnacademy.library.ai.agent.orchestrator.ToolBasedAiOrchestrationService;
import com.nhnacademy.library.ai.service.AiLibraryAssistantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Step 7 웹 테스트 컨트롤러 (Telegram 없음)
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class AiAssistantController {

    private final AiLibraryAssistantService aiLibraryAssistantService;
    private final ToolBasedAiOrchestrationService toolBasedAiOrchestrationService;

    @GetMapping("/")
    public String home() {
        return "redirect:/ai-assistant";
    }

    @GetMapping("/ai-assistant")
    public String assistantPage(@RequestParam(required = false) String question, Model model) {
        fillModel(model, question, "assistant", "단일 Agent — BookSearch + Review + LoanCheck");
        if (hasQuestion(question)) {
            run(model, () -> aiLibraryAssistantService.ask(question));
        }
        return "ai-assistant";
    }

    @GetMapping("/ai-orchestrator")
    public String orchestratorPage(@RequestParam(required = false) String question, Model model) {
        fillModel(model, question, "orchestrator", "@Tool 오케스트레이션 — LibraryTools + InternalBookTools");
        if (hasQuestion(question)) {
            run(model, () -> toolBasedAiOrchestrationService.ask(question));
        }
        return "ai-assistant";
    }

    @GetMapping(value = "/api/ai/assistant", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    @ResponseBody
    public String assistantApi(@RequestParam String question) {
        return aiLibraryAssistantService.ask(question);
    }

    @GetMapping(value = "/api/ai/orchestrator", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
    @ResponseBody
    public String orchestratorApi(@RequestParam String question) {
        return toolBasedAiOrchestrationService.ask(question);
    }

    private void fillModel(Model model, String question, String mode, String modeLabel) {
        model.addAttribute("question", question);
        model.addAttribute("mode", mode);
        model.addAttribute("modeLabel", modeLabel);
    }

    private boolean hasQuestion(String question) {
        return question != null && !question.isBlank();
    }

    private void run(Model model, java.util.function.Supplier<String> supplier) {
        try {
            String answer = supplier.get();
            if (answer == null || answer.isBlank()) {
                model.addAttribute("error", "AI가 빈 응답을 반환했습니다. 다시 시도해주세요.");
                model.addAttribute("success", false);
                return;
            }
            model.addAttribute("answer", answer);
            model.addAttribute("success", true);
        } catch (Exception e) {
            log.error("[Step7] AI 요청 실패", e);
            model.addAttribute("error", toUserMessage(e));
            model.addAttribute("success", false);
        }
    }

    private String toUserMessage(Exception e) {
        String message = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
        if (message.contains("504") || message.contains("timeout") || message.contains("Timeout")) {
            return """
                Ollama 서버가 응답 시간을 초과했습니다 (HTTP 504).
                - AI 답변 생성에 1~3분 걸릴 수 있습니다.
                - 동시에 여러 번 누르지 말고 한 번만 기다려주세요.
                - @Tool 오케스트레이션은 단일 Agent보다 더 오래 걸립니다.
                """;
        }
        return "AI 호출 중 오류: " + message;
    }
}