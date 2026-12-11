package expense_tracker.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import expense_tracker.dto.ExpenseRequestDTO;
import expense_tracker.dto.ExpenseResponseDTO;
import expense_tracker.entity.Expense;
import expense_tracker.repository.ExpenseRepository;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    // Constructor Injection
    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // Convert Entity to Response DTO
    private ExpenseResponseDTO convertToResponseDTO(Expense expense) {

        return new ExpenseResponseDTO(
            expense.getId(),
            expense.getTitle(),
            expense.getAmount(),
            expense.getCategory(),
            expense.getExpenseDate(),
            expense.getDescription()
        );
    }

    // Add Expense
    public ExpenseResponseDTO addExpense(ExpenseRequestDTO dto) {

        Expense expense = new Expense();

        expense.setTitle(dto.getTitle());
        expense.setAmount(dto.getAmount());
        expense.setCategory(dto.getCategory());
        expense.setExpenseDate(dto.getExpenseDate());
        expense.setDescription(dto.getDescription());

        Expense savedExpense = expenseRepository.save(expense);

        return convertToResponseDTO(savedExpense);
    }

    // Get All Expenses
    public List<ExpenseResponseDTO> getAllExpenses() {

        return expenseRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    // Get Expense By ID
    public ExpenseResponseDTO getExpenseById(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Expense not found with ID: " + id
                    )
                );

        return convertToResponseDTO(expense);
    }

    // Update Expense
    public ExpenseResponseDTO updateExpense(Long id, ExpenseRequestDTO dto) {

        Expense existingExpense = expenseRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Expense not found with ID: " + id
                    )
                );

        existingExpense.setTitle(dto.getTitle());
        existingExpense.setAmount(dto.getAmount());
        existingExpense.setCategory(dto.getCategory());
        existingExpense.setExpenseDate(dto.getExpenseDate());
        existingExpense.setDescription(dto.getDescription());

        Expense updatedExpense = expenseRepository.save(existingExpense);

        return convertToResponseDTO(updatedExpense);
    }

    // Delete Expense
    public void deleteExpense(Long id) {

        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                "Expense not found with ID: " + id
            );
        }

        expenseRepository.deleteById(id);
    }
}