package ourcorp.common.model.event;

import java.math.BigDecimal;
import java.util.UUID;
import static lombok.AccessLevel.PRIVATE;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor(force = true, access = PRIVATE)
public class AccountCreatedEvent {
    private UUID accountId;
    private BigDecimal initialBalance;
}

