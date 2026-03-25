package ourcorp.commandservice.controller;

import com.fasterxml.uuid.Generators;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import static org.springframework.http.HttpStatus.ACCEPTED;
import static org.springframework.http.HttpStatus.CREATED;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ourcorp.commandservice.command.CreateAccountCommand;
import ourcorp.commandservice.command.DepositMoneyCommand;
import ourcorp.commandservice.model.request.CreateUserRequest;
import ourcorp.commandservice.model.request.DepositRequest;
import ourcorp.commandservice.model.response.CreateUserResponse;

@RestController
@RequestMapping("/accounts")
@AllArgsConstructor
public class AccountController {

    private final CommandGateway commandGateway;

    @PostMapping
    @ResponseStatus(CREATED)
    public CompletableFuture<CreateUserResponse> create(@RequestBody CreateUserRequest request) {
        var accountId = Generators.timeBasedEpochGenerator().generate();
        return commandGateway
                .send(new CreateAccountCommand(accountId, request.getInitialBalance()))
                .thenApply(result -> new CreateUserResponse(accountId));
    }

    @ResponseStatus(ACCEPTED)
    @PutMapping("/{accountId}/deposit")
    public void deposit(@PathVariable UUID accountId, @RequestBody DepositRequest depositRequest) {
        commandGateway.send(new DepositMoneyCommand(accountId, depositRequest.getAmount()));
    }

}
