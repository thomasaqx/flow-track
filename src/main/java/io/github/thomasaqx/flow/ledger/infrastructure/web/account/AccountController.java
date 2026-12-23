package io.github.thomasaqx.flow.ledger.infrastructure.web.account;

import io.github.thomasaqx.flow.ledger.application.FindAccount;
import io.github.thomasaqx.flow.ledger.application.OpenAccount;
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

    public AccountController(OpenAccount openAccount, FindAccount findAccount) {
        this.openAccount = openAccount;
        this.findAccount = findAccount;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse open(@RequestBody OpenAccountRequest request) {
        var account = openAccount.execute(request.name());
        return new AccountResponse(account.getId(), account.getName(), account.getCreatedAt());
    }

    @GetMapping("/{id}")
    public AccountResponse find(@PathVariable UUID id) {
        var account = findAccount.execute(id);
        return new AccountResponse(account.getId(), account.getName(), account.getCreatedAt());
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> findAll() {
        List<AccountResponse> response = findAccount.executeList()
                .stream()
                .map(account -> new AccountResponse(account.getId(), account.getName(), account.getCreatedAt()))
                .toList();
        return ResponseEntity.ok(response);
    }
}
