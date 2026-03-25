package ourcorp.queryservice.dao.repository;

import java.util.UUID;
import org.springframework.data.repository.CrudRepository;
import ourcorp.queryservice.dao.entity.AccountBalanceEntity;

public interface AccountBalanceRepository extends CrudRepository<AccountBalanceEntity, UUID> {
}
