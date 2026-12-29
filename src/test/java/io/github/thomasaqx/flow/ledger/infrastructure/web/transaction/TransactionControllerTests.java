package io.github.thomasaqx.flow.ledger.infrastructure.web.transaction;

import com.jayway.jsonpath.JsonPath;
import io.github.thomasaqx.flow.TestcontainersConfiguration;
import io.github.thomasaqx.flow.ledger.application.account.OpenAccount;
import io.github.thomasaqx.flow.ledger.domain.transaction.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
class TransactionControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OpenAccount openAccount;

    @Autowired
    private TransactionRepository transactions;

    @Test
    void createsATransaction() throws Exception {
        var accountId = openAccount.execute("Nubank").getId();

        var response = postTransaction(accountId, """
                {"amount": 55.90, "type": "DEBIT", "occurredAt": "2026-12-20", "description": "NETFLIX.COM"}
                """)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accountId").value(accountId.toString()))
                .andExpect(jsonPath("$.amount").value(55.90))
                .andExpect(jsonPath("$.type").value("DEBIT"))
                .andExpect(jsonPath("$.occurredAt").value("2026-12-20"))
                .andExpect(jsonPath("$.description").value("NETFLIX.COM"))
                .andReturn().getResponse().getContentAsString();

        String id = JsonPath.read(response, "$.id");
        assertThat(transactions.findById(UUID.fromString(id))).isPresent();
    }

    @Test
    void returnsNotFoundWhenAccountDoesNotExist() throws Exception {
        postTransaction(UUID.randomUUID(), """
                {"amount": 55.90, "type": "DEBIT", "occurredAt": "2026-12-20"}
                """)
                .andExpect(status().isNotFound());
    }

    @Test
    void returnsBadRequestWhenAmountIsNegative() throws Exception {
        var accountId = openAccount.execute("Nubank").getId();

        postTransaction(accountId, """
                {"amount": -55.90, "type": "DEBIT", "occurredAt": "2026-12-20"}
                """)
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsBadRequestWhenAmountIsMissing() throws Exception {
        var accountId = openAccount.execute("Nubank").getId();

        postTransaction(accountId, """
                {"type": "DEBIT", "occurredAt": "2026-12-20"}
                """)
                .andExpect(status().isBadRequest());
    }

    private ResultActions postTransaction(UUID accountId, String body) throws Exception {
        return mockMvc.perform(post("/accounts/{accountId}/transactions", accountId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));
    }
}
