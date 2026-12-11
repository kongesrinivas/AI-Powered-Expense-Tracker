console.log("Expense Tracker JavaScript connected");

const API_URL = "/api/expenses";
let editingExpenseId = null;

async function loadExpenses() {

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch expenses");
        }

        const expenses = await response.json();

        const tableBody =
            document.getElementById("expenseTableBody");

        tableBody.innerHTML = "";

        expenses.forEach(expense => {

            const row = tableBody.insertRow();

            row.insertCell().textContent = expense.id;
            row.insertCell().textContent = expense.title;
            row.insertCell().textContent = "₹" + expense.amount;
            row.insertCell().textContent = expense.category;
            row.insertCell().textContent = expense.expenseDate;
			const actionCell = row.insertCell(5);

			const deleteButton = document.createElement("button");

			deleteButton.textContent = "Delete";
			deleteButton.className = "delete-btn";

			deleteButton.onclick = function() {
			    deleteExpense(expense.id);
			};

			actionCell.appendChild(deleteButton);
			
			const editButton = document.createElement("button");

			editButton.textContent = "Edit";
			editButton.className = "edit-btn";

			editButton.onclick = function() {
			    editExpense(expense);
			};

			actionCell.appendChild(editButton);

        });

    } catch (error) {

        console.error(error);
        alert("Unable to load expenses");

    }
}

loadExpenses();

// Add Expense

document.getElementById("expenseForm")
    .addEventListener("submit", async function(event) {

    event.preventDefault();

    const expense = {

        title: document.getElementById("title").value,

        amount: Number(
            document.getElementById("amount").value
        ),

        category: document.getElementById("category").value,

        expenseDate: document.getElementById("expenseDate").value,

        description: document.getElementById("description").value

    };

    try {

		const response = await fetch(
		    editingExpenseId === null
		        ? API_URL
		        : `${API_URL}/${editingExpenseId}`, {

		    method: editingExpenseId === null
		        ? "POST"
		        : "PUT",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(expense)

        });

        if (!response.ok) {
            const error = await response.text();
            alert(error);
            return;
        }

		alert(editingExpenseId === null
		    ? "Expense added successfully!"
		    : "Expense updated successfully!");

		editingExpenseId = null;
		document.querySelector("#expenseForm button[type='submit']")
		    .textContent = "Add Expense";

        document.getElementById("expenseForm").reset();

        loadExpenses();
		loadDashboard();
		loadCategoryExpenses();
		loadMonthlyExpenses();

    } catch (error) {

        console.error(error);

        alert("Unable to add expense");

    }

});

// Delete Expense

async function deleteExpense(id) {

    if (!confirm("Are you sure you want to delete this expense?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`, {

            method: "DELETE"

        });

        if (!response.ok) {
            throw new Error("Failed to delete expense");
        }

        alert("Expense deleted successfully!");

        loadExpenses();
		loadDashboard();

    } catch (error) {

        console.error(error);

        alert("Unable to delete expense");

    }
}
// Edit Expense

function editExpense(expense) {

    editingExpenseId = expense.id;
	document.querySelector("#expenseForm button[type='submit']")
	    .textContent = "Update Expense";

    document.getElementById("title").value =
        expense.title;

    document.getElementById("amount").value =
        expense.amount;

    document.getElementById("category").value =
        expense.category;

    document.getElementById("expenseDate").value =
        expense.expenseDate;

    document.getElementById("description").value =
        expense.description || "";

    document.getElementById("expenseForm")
        .scrollIntoView({ behavior: "smooth" });

}


// Load Dashboard Analytics

async function loadDashboard() {

    try {

        const response = await fetch("/api/analytics/total");

        if (!response.ok) {
            throw new Error("Failed to load total expenses");
        }

        const total = await response.json();

        document.getElementById("totalExpenses")
            .textContent = "₹" + total;
			
			const highestResponse = await fetch("/api/analytics/highest");

			if (!highestResponse.ok) {
			    throw new Error("Failed to load highest category");
			}

			const highest = await highestResponse.json();

			const category = Object.keys(highest)[0];

			document.getElementById("highestCategory")
			    .textContent = category || "-";

    } catch (error) {

        console.error(error);

    }

}

loadDashboard();
// Category-wise Expenses

async function loadCategoryExpenses() {

    try {

        const response = await fetch("/api/analytics/category");

        if (!response.ok) {
            throw new Error("Failed to load category expenses");
        }

        const categories = await response.json();

        const container =
            document.getElementById("categoryExpenses");

        container.innerHTML = "";

        for (const category in categories) {

            const p = document.createElement("p");

            p.textContent =
                category + " : ₹" + categories[category];

            container.appendChild(p);

        }

    } catch (error) {

        console.error(error);

    }

}

loadCategoryExpenses();

// Monthly Expenses

async function loadMonthlyExpenses() {

    try {

        const response = await fetch("/api/analytics/monthly");

        if (!response.ok) {
            throw new Error("Failed to load monthly expenses");
        }

        const months = await response.json();

        const container =
            document.getElementById("monthlyExpenses");

        container.innerHTML = "";

        for (const month in months) {

            const p = document.createElement("p");

            p.textContent =
                month + " : ₹" + months[month];

            container.appendChild(p);

        }

    } catch (error) {

        console.error(error);

    }

}

loadMonthlyExpenses();

// AI Expense Analysis

document.getElementById("analyzeButton")
    .addEventListener("click", async function() {

    const result = document.getElementById("aiAnalysis");

    result.textContent = "Analyzing your expenses...";

    try {

        const response = await fetch(
            "/api/ai/analyze-expenses"
        );

        if (!response.ok) {
            throw new Error("Failed to analyze expenses");
        }

		const data = await response.json();

		const cleanAnalysis = data.analysis
		    .replace(/^#{1,6}\s*/gm, "")
		    .replace(/\*\*/g, "")
		    .replace(/^\s*---\s*$/gm, "")
		    .replace(/^[ \t]*\*[ \t]+/gm, "• ");

		result.textContent = cleanAnalysis;

    } catch (error) {

        console.error(error);

        result.textContent = "Unable to analyze expenses";

    }

});

// Ask AI

document.getElementById("askButton")
    .addEventListener("click", async function() {

    const question = document.getElementById("question").value.trim();

    if (question === "") {
        alert("Please enter a question");
        return;
    }

    const answerBox = document.getElementById("aiAnswer");

    answerBox.textContent = "AI is thinking...";

    try {

        const response = await fetch("/api/ai/ask-expenses", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                question: question
            })

        });

        if (!response.ok) {
            throw new Error("Failed to get AI answer");
        }

        const data = await response.json();

        answerBox.textContent = data.answer;

    } catch (error) {

        console.error(error);

        answerBox.textContent = "Unable to get AI answer";

    }

});

let categoryChart;

async function loadCategoryChart() {

    try {

        const response = await fetch("/api/analytics/category");

        if (!response.ok) {
            throw new Error("Failed to load category chart");
        }

        const data = await response.json();

        if (categoryChart) {
            categoryChart.destroy();
        }

        categoryChart = new Chart(
            document.getElementById("categoryChart"),
            {
                type: "pie",

                data: {
                    labels: Object.keys(data),

                    datasets: [{
                        data: Object.values(data),

                        backgroundColor: [
                            "#3498db",
                            "#e74c3c",
                            "#2ecc71",
                            "#f39c12",
                            "#9b59b6"
                        ]
                    }]
                }
            }
        );

    } catch (error) {
        console.error(error);
    }
}

loadCategoryChart();


let monthlyChart;

async function loadMonthlyChart() {

    try {

        const response = await fetch("/api/analytics/monthly");

        if (!response.ok) {
            throw new Error("Failed to load monthly chart");
        }

        const data = await response.json();

        if (monthlyChart) {
            monthlyChart.destroy();
        }

        monthlyChart = new Chart(
            document.getElementById("monthlyChart"),
            {
                type: "bar",

                data: {
                    labels: Object.keys(data),

                    datasets: [{
                        label: "Monthly Expenses",
                        data: Object.values(data),
                        backgroundColor: "#3498db"
                    }]
                },

                options: {
                    scales: {
                        y: {
                            beginAtZero: true
                        }
                    }
                }
            }
        );

    } catch (error) {
        console.error(error);
    }
}

loadMonthlyChart();
