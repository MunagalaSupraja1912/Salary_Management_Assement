# Product Requirements Document: ACME HR Salary Management System

## Goal
Transition ACME Org's HR team from spreadsheet-based management to a scalable, web-based salary management application capable of efficiently handling 10,000+ global employee records.

## User Persona
* **Role:** HR Manager
* **Needs:** Fast data rendering, summary analytics, salary metrics visibility, and paginated record views.

## Scope & Features
1. **Salary Analytics Dashboard:** Real-time visibility into Total Employees, Average Salary, Max Salary, and Total Payroll.
2. **Paginated Data Table:** Server-side pagination (10 records/page) handling 10,000+ employee rows smoothly.
3. **Multi-Currency/Global View:** Displaying salaries across departments and countries.

## Out of Scope (Trade-offs & Reasoning)
* **Writing/Editing Data:** Kept read-only for MVP focus to ensure analytical performance & core UI stability.
* **Auth/Role Management:** Excluded to prioritize core functionality & engineering responsiveness under constraint.