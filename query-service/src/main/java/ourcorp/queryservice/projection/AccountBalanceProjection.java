package ourcorp.queryservice.projection;

import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import ourcorp.common.model.event.AccountCreatedEvent;
import ourcorp.common.model.event.MoneyDepositedEvent;
import ourcorp.queryservice.dao.entity.AccountBalanceEntity;
import ourcorp.queryservice.dao.repository.AccountBalanceRepository;
import ourcorp.queryservice.model.query.GetBalanceQuery;
import ourcorp.queryservice.model.response.AccountBalanceResponse;

@RequiredArgsConstructor
@Component
public class AccountBalanceProjection {

    private final AccountBalanceRepository repository;

    @EventHandler
    public void on(AccountCreatedEvent event) {
        repository.save(new AccountBalanceEntity(event.getAccountId(), event.getInitialBalance()));
    }

    @EventHandler
    public void on(MoneyDepositedEvent event) {
        repository.findById(event.getAccountId()).ifPresent(acc -> {
            acc.setBalance(acc.getBalance().add(event.getAmount()));
            repository.save(acc);
        });
    }

    @QueryHandler
    public AccountBalanceResponse handle(GetBalanceQuery query) {
        return repository.findById(query.getAccountId()).
                map(accountBalanceEntity -> new AccountBalanceResponse(accountBalanceEntity.getBalance()))
                .get();
    }

}
