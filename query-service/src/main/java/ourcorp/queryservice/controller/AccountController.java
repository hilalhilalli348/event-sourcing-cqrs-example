package ourcorp.queryservice.controller;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ourcorp.queryservice.model.query.GetBalanceQuery;
import ourcorp.queryservice.model.response.AccountBalanceResponse;

@RestController
@RequestMapping("/accounts")
@AllArgsConstructor
public class AccountController {

    private final QueryGateway queryGateway;

    @GetMapping("/{accountId}/balance")
    public CompletableFuture<AccountBalanceResponse> getBalance(@PathVariable UUID accountId) {
        return queryGateway.query(new GetBalanceQuery(accountId), AccountBalanceResponse.class);
    }

}
