package expense_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

import expense_tracker.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long>{
	
	List<Expense> findByExpenseDateBetween(
	        LocalDate startDate,
	        LocalDate endDate);

	
}
