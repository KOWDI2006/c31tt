package jar.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jar.model.User;
import jar.repository.TransactionRepository;

@Service
public class TransactionService<S> {

    @Autowired
    private TransactionRepository repo;

    public void save(jar.model.Transaction transaction){
        repo.save(transaction);
    }

    public List<jar.model.Transaction> getAll(User user){
        return repo.findByUser(user);
    }
}