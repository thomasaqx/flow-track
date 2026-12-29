package io.github.thomasaqx.flow.ledger.infrastructure.web.account;

import io.github.thomasaqx.flow.TestcontainersConfiguration;
import io.github.thomasaqx.flow.ledger.application.account.OpenAccount;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
class AccountControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OpenAccount openAccount;

    @Test
    void opensAnAccount() throws Exception {
        mockMvc.perform(post("/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"Nubank\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.name").value("Nubank"))
                .andExpect(jsonPath("$.createdAt").isNotEmpty());
    }

    @Test
    void findsAnAccountById() throws Exception {
        var account = openAccount.execute("Itau");

        mockMvc.perform(get("/accounts/{id}", account.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(account.getId().toString()))
                .andExpect(jsonPath("$.name").value("Itau"));
    }

    @Test
    void listsAccounts() throws Exception {
        var account = openAccount.execute("Inter");

        mockMvc.perform(get("/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id").value(hasItem(account.getId().toString())));
    }

    @Test
    void returnsNotFoundWhenAccountDoesNotExist() throws Exception {
        var id = UUID.randomUUID();

        mockMvc.perform(get("/accounts/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Account not found: " + id));
    }

    @Test
    void returnsBadRequestWhenNameIsBlank() throws Exception {
        mockMvc.perform(post("/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\": \"   \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void deletesAnAccount() throws Exception {
        var account = openAccount.execute("Nubank");

        mockMvc.perform(delete("/accounts/{id}", account.getId()))
                .andExpect(status().is2xxSuccessful());

        mockMvc.perform(get("/accounts/{id}", account.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void returnsNotFoundWhenDeletingAnAccountThatDoesNotExist() throws Exception {
        mockMvc.perform(delete("/accounts/{id}", UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    void refusesToDeleteAnAccountWithTransactions() throws Exception {
        var account = openAccount.execute("Nubank");
        mockMvc.perform(post("/accounts/{id}/transactions", account.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"amount\": 55.90, \"type\": \"DEBIT\", \"occurredAt\": \"2026-12-20\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/accounts/{id}", account.getId()))
                .andExpect(status().isConflict());
    }
}
