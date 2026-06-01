package com.ruchika.expense_tracker.service;
import com.ruchika.expense_tracker.repository.ExpenseRepository;
import com.ruchika.expense_tracker.entity.Expense;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }


    public Expense createExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }


    public Expense getExpenseById(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
    }
    public void deleteExpense(Long id){
        expenseRepository.deleteById(id);
    }
    public Expense updateExpense(Expense expense, Long id){
        Expense existingExpense=expenseRepository.findById(id).orElseThrow(() -> new RuntimeException("Expense not found"));;
        existingExpense.setTitle(expense.getTitle());
        existingExpense.setAmount(expense.getAmount());
        existingExpense.setCategory(expense.getCategory());
        existingExpense.setDescription(expense.getDescription());
        return expenseRepository.save(existingExpense);
    }
}
