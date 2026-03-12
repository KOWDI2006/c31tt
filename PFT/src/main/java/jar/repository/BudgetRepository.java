package jar.repository;



import jar.model.Budget;
import jar.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {

    // Get all budgets for a user
    List<Budget> findByUser(User user);

    // Get budget by category
    Optional<Budget> findByUserAndCategory(User user, String category);

    // Delete budget by category
    void deleteByUserAndCategory(User user, String category);
}