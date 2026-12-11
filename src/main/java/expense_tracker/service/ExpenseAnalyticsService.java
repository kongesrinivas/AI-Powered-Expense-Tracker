package expense_tracker.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import expense_tracker.entity.Expense;
import expense_tracker.repository.ExpenseRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.YearMonth;
import java.util.TreeMap;
import java.time.LocalDate;

@Service
public class ExpenseAnalyticsService {

    private final ExpenseRepository expenseRepository;

    // Constructor Injection
    public ExpenseAnalyticsService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // Calculate Total Expenses
    public BigDecimal getTotalExpenses() {

        return expenseRepository.findAll()
                .stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public Map<String, BigDecimal> getCategoryWiseExpenses() {

        return expenseRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Expense::getAmount,
                                BigDecimal::add
                        )
                ));
    }
    public Map<String, BigDecimal> getHighestSpendingCategory() {

        return getCategoryWiseExpenses()
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> Map.of(
                        entry.getKey(),
                        entry.getValue()
                ))
                .orElse(Map.of());
    }
    public Map<String, BigDecimal> getMonthlyExpenses() {

        Map<String, BigDecimal> monthlyExpenses = new TreeMap<>();

        List<Expense> expenses = expenseRepository.findAll();

        for (Expense expense : expenses) {

            if (expense.getExpenseDate() == null) {
                continue;
            }

            String month = YearMonth.from(
                    expense.getExpenseDate()).toString();

            BigDecimal amount = expense.getAmount();

            BigDecimal previousAmount =
                    monthlyExpenses.getOrDefault(
                            month, BigDecimal.ZERO);

            monthlyExpenses.put(
                    month, previousAmount.add(amount));
        }

        return monthlyExpenses;
    }
    public List<Expense> getExpensesByDateRange(
            LocalDate startDate, LocalDate endDate) {

        return expenseRepository.findByExpenseDateBetween(
                startDate, endDate);
    }
}