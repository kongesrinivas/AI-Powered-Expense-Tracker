package expense_tracker.controller;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import expense_tracker.service.ExpenseAnalyticsService;
import java.util.Map;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.format.annotation.DateTimeFormat;
import expense_tracker.entity.Expense;
@RestController
@RequestMapping("/api/analytics")
public class ExpenseAnalyticsController {

    private final ExpenseAnalyticsService analyticsService;

    // Constructor Injection
    public ExpenseAnalyticsController(
            ExpenseAnalyticsService analyticsService) {

        this.analyticsService = analyticsService;
    }

    // Get Total Expenses
    @GetMapping("/total")
    public BigDecimal getTotalExpenses() {

        return analyticsService.getTotalExpenses();
    }
    @GetMapping("/category")
    public Map<String, BigDecimal> getCategoryWiseExpenses() {

        return analyticsService.getCategoryWiseExpenses();
    }
    @GetMapping("/highest")
    public Map<String, BigDecimal> getHighestSpendingCategory() {

        return analyticsService.getHighestSpendingCategory();
    }
    @GetMapping("/monthly")
    public Map<String, BigDecimal> getMonthlyExpenses() {

        return analyticsService.getMonthlyExpenses();
    }
    @GetMapping("/date-range")
    public List<Expense> getExpensesByDateRange(
            @RequestParam("startDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam("endDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate) {

        return analyticsService.getExpensesByDateRange(
                startDate, endDate);
    }
}