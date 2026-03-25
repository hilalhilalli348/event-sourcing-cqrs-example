package ourcorp.queryservice.model.response;


import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AccountBalanceResponse {
    private BigDecimal balance;
}
