package com.yassine.chatbotservice.controller;

import com.yassine.chatbotservice.service.BankApiService;
import org.springframework.web.bind.annotation.*;

/**
 * @author pc
 **/
@RestController
@RequestMapping("/api/chat")
@CrossOrigin("*")
public class ChatController {

    private final BankApiService bankApiService;

    public ChatController(BankApiService bankApiService) {
        this.bankApiService = bankApiService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String message = request.getMessage().toLowerCase();

        if (message.contains("bénéficiaire")
                || message.contains("beneficiaire")) {

            return new ChatResponse(
                    "Voici la liste des bénéficiaires :",
                    bankApiService.getBeneficiaries()
            );
        }

        if (message.contains("virement")) {

            return new ChatResponse(
                    "Voici la liste des virements :",
                    bankApiService.getTransfers()
            );
        }

        return new ChatResponse(
                "Bonjour ! Je peux consulter vos bénéficiaires et vos virements.",
                ""
        );
    }

    public static class ChatRequest {

        private String message;

        public ChatRequest() {}

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }

    public static class ChatResponse {

        private String response;
        private String data;

        public ChatResponse(String response, String data) {
            this.response = response;
            this.data = data;
        }

        public String getResponse() {
            return response;
        }

        public String getData() {
            return data;
        }
    }
}