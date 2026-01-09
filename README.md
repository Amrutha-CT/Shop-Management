Steam and Style - Laundry Management System
A professional Spring Boot web application designed to streamline operations for garment care and laundry businesses. This system provides distinct interfaces for administrators and staff to manage orders, track expenses, and generate branded business reports.

🚀 Key Features
🛠 Administrative Dashboard
Cloth Rate Management: Full CRUD functionality to define and update service rates for different garment types.

Worker Management: Create and manage staff profiles and credentials.

Financial Oversight: View all business expenses and track staff salary payouts.

Branded Reporting: Export comprehensive business data into a professional Excel file named SteamAndStyle_Report.xlsx.

👔 Worker Interface
Streamlined Order Entry: Simplified form for workers to register new customer orders.

Order Tracking: View current orders with one-click toggles for Work Status (Pending/Completed) and Payment Status (Pending/Paid).

Expense Logging: Dedicated section for workers to log general operational expenses.

Smart Redirects: Intelligent session-based logic ensures workers always return to their dashboard after performing actions like saving or updating orders.

🔐 Secure Authentication
Role-Based Access Control (RBAC): Distinct views and permissions for ADMIN and WORKER roles.

Password Management: Secure password update functionality for all users within their respective settings pages.

💻 Tech Stack
Backend: Java / Spring Boot.

Frontend: Thymeleaf, HTML5, CSS3 (Google Fonts: Josefin Slab).

Data Handling: Spring Data JPA.

Reporting: Apache POI (for Excel Export).
