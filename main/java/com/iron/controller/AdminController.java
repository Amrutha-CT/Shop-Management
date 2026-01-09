package com.iron.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.iron.entity.ClothRate;
import com.iron.entity.Expense;
import com.iron.entity.Order;
import com.iron.entity.Worker;
import com.iron.service.ClothRateService;
import com.iron.service.ExcelExportService;
import com.iron.service.ExpenseService;
import com.iron.service.OrderService;
import com.iron.service.ReportService;
import com.iron.service.UserService;
import com.iron.service.WorkerService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

	@Autowired
	private ClothRateService clothRateService;
	@Autowired
	private WorkerService workerService;
	@Autowired
	private OrderService orderService;
	@Autowired
	private ExpenseService expenseService;
	@Autowired
	private UserService userService;
	@Autowired
	private ReportService reportService;
	@Autowired
	private ExcelExportService excelExportService;

	// ==========================================
	// 1. DASHBOARD & CLOTH RATES (ADMIN)
	// ==========================================
	@GetMapping("/admin")
	public String adminDashboard(Model model) {
		model.addAttribute("clothRates", clothRateService.getAllClothRates());
		model.addAttribute("newCloth", new ClothRate());
		return "admin";
	}

	@PostMapping("/admin/save")
	public String saveCloth(@ModelAttribute("newCloth") ClothRate clothRate) {
		clothRateService.saveClothRate(clothRate);
		return "redirect:/admin";
	}

	@GetMapping("/admin/edit/{id}")
	public String editCloth(@PathVariable Long id, Model model) {
		ClothRate cloth = clothRateService.getClothRateById(id);
		model.addAttribute("newCloth", cloth);
		model.addAttribute("clothRates", clothRateService.getAllClothRates());
		return "admin";
	}

	@GetMapping("/admin/delete/{id}")
	public String deleteCloth(@PathVariable Long id) {
		clothRateService.deleteClothRateById(id);
		return "redirect:/admin";
	}

	// ==========================================
	// 2. WORKER MANAGEMENT (ADMIN)
	// ==========================================
	@GetMapping("/admin/workers")
	public String viewWorkers(Model model) {
		model.addAttribute("workers", workerService.getAllWorkers());
		model.addAttribute("newWorker", new Worker());
		return "workers";
	}

	@PostMapping("/admin/workers/save")
	public String saveWorker(@ModelAttribute("newWorker") Worker worker) {
		workerService.saveWorker(worker);
		return "redirect:/admin/workers";
	}

	@GetMapping("/admin/workers/edit/{id}")
	public String editWorker(@PathVariable Long id, Model model) {
		Worker worker = workerService.getWorkerById(id);
		model.addAttribute("newWorker", worker);
		model.addAttribute("workers", workerService.getAllWorkers());
		return "workers";
	}

	@GetMapping("/admin/workers/delete/{id}")
	public String deleteWorker(@PathVariable Long id) {
		workerService.deleteWorker(id);
		return "redirect:/admin/workers";
	}

	// ==========================================
    // 3. ORDER MANAGEMENT (REPLACEMENT CODE)
    // ==========================================
    @GetMapping("/admin/orders")
    public String viewOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        model.addAttribute("clothRates", clothRateService.getAllClothRates());
        model.addAttribute("newOrder", new Order());
        return "orders";
    }

    @PostMapping("/admin/orders/save")
    public String saveOrder(@ModelAttribute("newOrder") Order order, HttpSession session, HttpServletRequest request) {
        orderService.processAndSaveOrder(order, request);
        
        // Use a null-safe comparison to check for worker role
        String role = (String) session.getAttribute("role");
        if ("WORKER".equalsIgnoreCase(role)) {
            return "redirect:/worker/home";
        }
        return "redirect:/admin/orders";
    }

    @GetMapping("/admin/orders/pay/{id}")
    public String togglePayment(@PathVariable Long id, HttpSession session) {
        orderService.togglePaymentStatus(id);
        
        String role = (String) session.getAttribute("role");
        if ("WORKER".equalsIgnoreCase(role)) {
            return "redirect:/worker/home";
        }
        return "redirect:/admin/orders";
    }

    @GetMapping("/admin/orders/work/{id}")
    public String toggleWork(@PathVariable Long id, HttpSession session) {
        orderService.toggleWorkStatus(id);
        
        String role = (String) session.getAttribute("role");
        if ("WORKER".equalsIgnoreCase(role)) {
            return "redirect:/worker/home";
        }
        return "redirect:/admin/orders";
    }

    @GetMapping("/admin/orders/delete/{id}")
    public String deleteOrder(@PathVariable Long id, HttpSession session) {
        orderService.deleteOrder(id);
        
        String role = (String) session.getAttribute("role");
        if ("WORKER".equalsIgnoreCase(role)) {
            return "redirect:/worker/home";
        }
        return "redirect:/admin/orders";
    }

	// ==========================================
	// 4. EXPENSE & SALARY MANAGEMENT
	// ==========================================
	@GetMapping("/admin/expense")
	public String viewExpenseAndSalary(Model model) {
		model.addAttribute("workers", workerService.getAllWorkers());
		model.addAttribute("expenses", expenseService.getAllExpenses());
		model.addAttribute("newExpense", new Expense());
		return "expense";
	}

	@PostMapping("/admin/expense/save")
	public String saveExpense(@ModelAttribute("newExpense") Expense expense,
			@RequestParam(value = "formType", required = false) String formType, HttpSession session) {
		String role = (String) session.getAttribute("role");
		expenseService.saveExpense(expense, formType, role);
		return "WORKER".equalsIgnoreCase(role) ? "redirect:/worker/expense" : "redirect:/admin/expense";
	}

	@GetMapping("/admin/expense/edit/{id}")
	public String editExpense(@PathVariable Long id, Model model) {
		Expense expense = expenseService.getExpenseById(id);
		model.addAttribute("newExpense", expense);
		model.addAttribute("expenses", expenseService.getAllExpenses());
		model.addAttribute("workers", workerService.getAllWorkers());
		return "expense";
	}

	@GetMapping("/admin/expense/delete/{id}")
	public String deleteExpense(@PathVariable Long id, HttpSession session) {
		expenseService.deleteExpense(id);
		String role = (String) session.getAttribute("role");
		return "WORKER".equalsIgnoreCase(role) ? "redirect:/worker/expense" : "redirect:/admin/expense";
	}

	// ==========================================
	// 5. WORKER DASHBOARD ROUTES
	// ==========================================
	@GetMapping("/worker/home")
	public String workerHome(Model model) {
		model.addAttribute("orders", orderService.getAllOrders());
		model.addAttribute("clothRates", clothRateService.getAllClothRates());
		model.addAttribute("newOrder", new Order());
		return "worker";
	}

	@GetMapping("/worker/expense")
	public String viewWorkerExpenses(Model model) {
		model.addAttribute("expenses", expenseService.getGeneralExpenses());
		model.addAttribute("newExpense", new Expense());
		return "worker-expense";
	}

	// ==========================================
	// 6. REPORTS & STEAM AND STYLE EXCEL
	// ==========================================
	@GetMapping("/admin/reports")
	public String viewReports(@RequestParam(required = false) String range,
			@RequestParam(required = false) String startDate, @RequestParam(required = false) String endDate,
			Model model) {
		Map<String, Object> reportData = reportService.getReportData(range, startDate, endDate);
		model.addAllAttributes(reportData);
		return "reports";
	}

	@GetMapping("/admin/reports/export")
	public void exportReports(HttpServletResponse response) throws IOException {
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=SteamAndStyle_Report.xlsx");
		excelExportService.exportToExcel(response);
	}

	// ==========================================
	// 7. SETTINGS & PASSWORD (ADMIN & WORKER)
	// ==========================================
	@GetMapping("/admin/settings")
	public String viewSettings(Model model, HttpServletRequest request) {
		String username = (String) request.getSession().getAttribute("loggedInUser");
		model.addAttribute("username", username);
		return "settings";
	}

	@GetMapping("/worker/settings")
	public String viewWorkerSettings(Model model, HttpServletRequest request) {
		String username = (String) request.getSession().getAttribute("loggedInUser");
		model.addAttribute("username", username);
		return "worker-settings";
	}

	@PostMapping("/shared/settings/change-password")
	public String changePassword(@RequestParam String oldPassword, @RequestParam String newPassword,
			HttpServletRequest request, HttpSession session, Model model) {
		String username = (String) request.getSession().getAttribute("loggedInUser");
		String role = (String) session.getAttribute("role");
		boolean success = userService.updatePassword(username, oldPassword, newPassword);

		if (success) {
			model.addAttribute("success", "Password updated successfully!");
		} else {
			model.addAttribute("error", "Current password is incorrect.");
		}

		model.addAttribute("username", username);
		return "WORKER".equalsIgnoreCase(role) ? "worker-settings" : "settings";
	}

	@GetMapping("/logout")
	public String logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return "redirect:/login";
	}
}