package jar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jar.model.Budget;
import jar.model.User;
import jar.repository.BudgetRepository;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepository repo;

    public void save(Budget b){
        repo.save(b);
    }

    public List<Budget> getAll(User user){
        return repo.findByUser(user);
    }
}