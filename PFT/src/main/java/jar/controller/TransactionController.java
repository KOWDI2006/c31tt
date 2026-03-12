package jar.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;

import jar.model.Transaction;
import jar.service.TransactionService;

@Controller
public class TransactionController {

    @Autowired
    private TransactionService service;

    @GetMapping("/transactions")
    public String transactions(){
        return "transactions";
    }

    @GetMapping("/add-transaction")
    public String addPage(Model model){
        model.addAttribute("transaction", new Transaction());
        return "add-transaction";
    }

    @PostMapping("/add-transaction")
    public String save(Transaction transaction){
        transaction.setDate(LocalDate.now());
        service.save(transaction);
        return "redirect:/transactions";
    }
}