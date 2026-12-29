package io.github.thomasaqx.flow.ledger.infrastructure.web.account;

import io.github.thomasaqx.flow.ledger.application.account.DeleteAccount;
import io.github.thomasaqx.flow.ledger.application.account.FindAccount;
import io.github.thomasaqx.flow.ledger.application.account.OpenAccount;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final OpenAccount openAccount;
    private final FindAccount findAccount;
    private final DeleteAccount deleteAccount;

    public AccountController(OpenAccount openAccount, FindAccount findAccount, DeleteAccount deleteAccount) {
        this.openAccount = openAccount;
        this.findAccount = findAccount;
        this.deleteAccount = deleteAccount;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponseDTO open(@RequestBody OpenAccountRequestDTO requestDTO) {
        var account = openAccount.execute(requestDTO.name());
        return new AccountResponseDTO(account.getId(), account.getName(), account.getCreatedAt());
    }

    @GetMapping("/{id}")
    public AccountResponseDTO find(@PathVariable UUID id) {
        var account = findAccount.execute(id);
        return new AccountResponseDTO(account.getId(), account.getName(), account.getCreatedAt());
    }

    @GetMapping
    public ResponseEntity<List<AccountResponseDTO>> findAll() {
        List<AccountResponseDTO> response = findAccount.executeList()
                .stream()
                .map(account -> new AccountResponseDTO(account.getId(), account.getName(), account.getCreatedAt()))
                .toList();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public AccountResponseDTO delete(@PathVariable UUID id){
        var account = findAccount.execute(id);
        deleteAccount.execute(account.getId());
        return new AccountResponseDTO(account.getId(), account.getName(), account.getCreatedAt());
    }
}
