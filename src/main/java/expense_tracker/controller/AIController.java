package expense_tracker.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import expense_tracker.ai.GeminiAIService;
import expense_tracker.dto.ExpenseResponseDTO;
import expense_tracker.service.ExpenseService;
import expense_tracker.service.ExpenseAnalyticsService;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    private final GeminiAIService geminiAIService;
    private final ExpenseService expenseService;
    private final ExpenseAnalyticsService analyticsService;

    // Constructor Injection
    public AIController(
            GeminiAIService geminiAIService,
            ExpenseService expenseService,
            ExpenseAnalyticsService analyticsService) {

        this.geminiAIService = geminiAIService;
        this.expenseService = expenseService;
        this.analyticsService = analyticsService;
    }

    // Analyze Expenses
    @GetMapping("/analyze-expenses")
    public Map<String, String> analyzeExpenses() {

        List<ExpenseResponseDTO> expenses =
                expenseService.getAllExpenses();

        if (expenses.isEmpty()) {
            return Map.of("analysis",
                    "No expenses found. Please add expenses first.");
        }

        StringBuilder prompt = new StringBuilder();

        // Add calculated expense information
        prompt.append("Total expenses: ")
              .append(analyticsService.getTotalExpenses())
              .append("\n");

        prompt.append("Category-wise expenses: ")
              .append(analyticsService.getCategoryWiseExpenses())
              .append("\n");

        prompt.append("Highest spending category: ")
              .append(analyticsService.getHighestSpendingCategory())
              .append("\n");

        prompt.append("Analyze these expenses in simple words.\n");
        prompt.append("Explain spending patterns and give saving suggestions.\n");

        // Add individual expense details
        for (ExpenseResponseDTO expense : expenses) {

            prompt.append("Title: ")
                  .append(expense.getTitle())
                  .append(", Amount: ")
                  .append(expense.getAmount())
                  .append(", Category: ")
                  .append(expense.getCategory())
                  .append(", Date: ")
                  .append(expense.getExpenseDate())
                  .append("\n");
        }

        // Send prompt to Gemini
        String answer =
                geminiAIService.askGemini(prompt.toString());

        return Map.of("analysis", answer);
    }

    // Ask Questions About Expenses
    @PostMapping("/ask-expenses")
    public Map<String, String> askAboutExpenses(
            @RequestBody Map<String, String> request) {

        // Get the user's question
        String question = request.get("question");

        // Fetch expenses from PostgreSQL
        List<ExpenseResponseDTO> expenses =
                expenseService.getAllExpenses();

        // Check whether expenses exist
        if (expenses.isEmpty()) {
            return Map.of("answer",
                    "No expenses found. Please add expenses first.");
        }

        // Prepare the prompt
        StringBuilder prompt = new StringBuilder();

        prompt.append("Answer the user's question using only these expenses.\n");
        prompt.append("If the data is insufficient, say so.\n");
        prompt.append("Expenses:\n");

        for (ExpenseResponseDTO expense : expenses) {

            prompt.append("Title: ")
                  .append(expense.getTitle())
                  .append(", Amount: ")
                  .append(expense.getAmount())
                  .append(", Category: ")
                  .append(expense.getCategory())
                  .append(", Date: ")
                  .append(expense.getExpenseDate())
                  .append("\n");
        }

        // Add the user's question
        prompt.append("\nUser question: ")
              .append(question);

        // Send everything to Gemini
        String answer =
                geminiAIService.askGemini(prompt.toString());

        // Return Gemini's answer
        return Map.of("answer", answer);
    }
}