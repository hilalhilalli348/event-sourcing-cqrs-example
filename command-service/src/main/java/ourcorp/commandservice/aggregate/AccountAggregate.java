package ourcorp.commandservice.aggregate;

import java.math.BigDecimal;
import java.util.UUID;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import ourcorp.commandservice.command.CreateAccountCommand;
import ourcorp.commandservice.command.DepositMoneyCommand;
import ourcorp.common.model.event.AccountCreatedEvent;
import ourcorp.common.model.event.MoneyDepositedEvent;

@Aggregate
@NoArgsConstructor
public class AccountAggregate {

    private static final BigDecimal MAX_BALANCE = new BigDecimal("1000000");

    @AggregateIdentifier
    private UUID accountId;
    private BigDecimal balance;

    @CommandHandler
    public AccountAggregate(CreateAccountCommand command) {

        if (command.getAccountId() == null) {
            throw new IllegalArgumentException("AccountId cannot be null");
        }

        if (command.getInitialBalance() == null) {
            throw new IllegalArgumentException("Initial balance cannot be null");
        }

        if (command.getInitialBalance().signum() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }

        AggregateLifecycle.apply(
                new AccountCreatedEvent(
                        command.getAccountId(),
                        command.getInitialBalance()
                )
        );

    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
    }

    @CommandHandler
    public void handle(DepositMoneyCommand command) {

        if (command.getAmount() == null) {
            throw new IllegalArgumentException("Deposit amount cannot be null");
        }

        if (command.getAmount().signum() <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }

        var newBalance = this.balance.add(command.getAmount());

        if (newBalance.compareTo(MAX_BALANCE) > 0) {
            throw new IllegalArgumentException("Balance limit exceeded");
        }

        AggregateLifecycle.apply(
                new MoneyDepositedEvent(this.accountId, command.getAmount())
        );

    }

    @EventSourcingHandler
    public void on(MoneyDepositedEvent event) {
        this.balance = this.balance.add(event.getAmount());
    }

}