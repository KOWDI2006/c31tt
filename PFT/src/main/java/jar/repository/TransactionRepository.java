package jar.repository;



import jar.model.Transaction;
import jar.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Get all transactions for a user
    List<Transaction> findByUser(User user);

    // Get transactions by type (INCOME / EXPENSE)
    List<Transaction> findByUserAndType(User user, String type);

    // Get transactions between dates (for reports)
    List<Transaction> findByUserAndDateBetween(User user, LocalDate start, LocalDate end);

    // Get transactions by category
    List<Transaction> findByUserAndCategory(User user, String category);
}