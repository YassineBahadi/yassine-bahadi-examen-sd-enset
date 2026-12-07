package com.yassine.chatbotservice.mcp;

import com.yassine.chatbotservice.service.BankApiService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

/**
 * @author pc
 **/
@Component
public class BankMcpTools {

    private final BankApiService bankApiService;

    public BankMcpTools(BankApiService bankApiService) {
        this.bankApiService = bankApiService;
    }

    @McpTool(description = "Consulter la liste des bénéficiaires bancaires")
    public String getBeneficiaries() {
        return bankApiService.getBeneficiaries();
    }

    @McpTool(description = "Consulter la liste des virements bancaires")
    public String getTransfers() {
        return bankApiService.getTransfers();
    }
}