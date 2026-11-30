# SQL & Relational Database Practical Exercises

Hey there! 👋 Welcome to my SQL practical exercises repository.

This collection contains 45 hands-on SQL queries and scripts addressing common database challenges—ranging from foundational schema design and data population to complex data retrieval, conditional updates, multi-table joins, and aggregate analytical reporting.

---

## 📂 Structural Breakdown & Learning Roadmap

The exercises (`Question_01.sql` through `Question_45.sql`) are grouped into five logical learning phases:

### 1. DDL: Table Creation & Schema Design (Questions 1 – 10)
Defines relational schemas with appropriate data types (`INT`, `VARCHAR`, `DECIMAL`, `DATE`), primary keys, and foreign key relationships.

| File | Entity / Domain | Key SQL Concepts |
| :--- | :--- | :--- |
| **[`Question_01.sql`](./Question_01.sql)** | **College Course Catalog** | Basic table definition with numeric and string types. |
| **[`Question_02.sql`](./Question_02.sql)** | **Hospital Patient Records** | Demographic and patient attribute schema structure. |
| **[`Question_03.sql`](./Question_03.sql)** | **Employee Management** | Employee records, salary fields, and departmental affiliations. |
| **[`Question_04.sql`](./Question_04.sql)** | **Online Product Catalog** | Inventory schemas, SKU identifiers, and price definitions. |
| **[`Question_05.sql`](./Question_05.sql)** | **Library Member Registration** | User contact records, registration dates, and status fields. |
| **[`Question_06.sql`](./Question_06.sql)** | **Bank Account Management** | Financial accounts with precision monetary types (`DECIMAL`). |
| **[`Question_07.sql`](./Question_07.sql)** | **Employee Attendance System** | Time tracking, daily punch logs, and shift timestamps. |
| **[`Question_08.sql`](./Question_08.sql)** | **Customer & Order Management** | Modeling 1-to-many relationships across customers and purchases. |
| **[`Question_09.sql`](./Question_09.sql)** | **Department & Employee Relational Model** | Foreign keys linking employees to administrative departments. |
| **[`Question_10.sql`](./Question_10.sql)** | **Student Course Enrollment System** | Junction table structure to model many-to-many academic enrollments. |

---

### 2. DML: Data Ingestion & Seeding (Questions 11 – 15)
Populates created schemas using standard multi-row `INSERT INTO` statements.

| File | Target Table | Scope of Data |
| :--- | :--- | :--- |
| **[`Question_11.sql`](./Question_11.sql)** | `courses` | Seeding academic curriculum records, durations, and fee tiers. |
| **[`Question_12.sql`](./Question_12.sql)** | `patients` | Loading outpatient profiles across different cities and demographics. |
| **[`Question_13.sql`](./Question_13.sql)** | `employees` | Inserting staff records with department assignments and salaries. |
| **[`Question_14.sql`](./Question_14.sql)** | `bank_accounts` | Initializing customer balances, account numbers, and account types. |
| **[`Question_15.sql`](./Question_15.sql)** | `students` | Adding verified student registration and contact records. |

---

### 3. DQL: Filtering, Pattern Matching & Queries (Questions 16 – 25)
Focuses on expressive data filtering using `WHERE`, logical operators (`AND`, `OR`, `NOT`), range checks (`BETWEEN`), lists (`IN`), and pattern matching (`LIKE`).

| File | Scenario | Filtering Techniques |
| :--- | :--- | :--- |
| **[`Question_16.sql`](./Question_16.sql)** | Find Active Employees | Simple boolean condition filtering. |
| **[`Question_17.sql`](./Question_17.sql)** | Employees in Selected Departments | Multi-value membership filtering with `IN (...)`. |
| **[`Question_18.sql`](./Question_18.sql)** | Products Within a Price Range | Boundary range evaluation with `BETWEEN ... AND ...`. |
| **[`Question_19.sql`](./Question_19.sql)** | Customers by Name Pattern | Wildcard pattern matching (`LIKE 'A%'` / `LIKE '%son'`). |
| **[`Question_20.sql`](./Question_20.sql)** | Department & Salary Thresholds | Compound logic combining multiple conditions using `AND`. |
| **[`Question_21.sql`](./Question_21.sql)** | Products by Category & Substring | Matching text fragments within specific catalog categories. |
| **[`Question_22.sql`](./Question_22.sql)** | High-Value Orders | Filtering transactions surpassing specific threshold values. |
| **[`Question_23.sql`](./Question_23.sql)** | Customers by City & Name Criteria | Multi-column filtering combining city matching with name patterns. |
| **[`Question_24.sql`](./Question_24.sql)** | Experience & Compensation Queries | Seniority-based filtering combining years of experience and pay grade. |
| **[`Question_25.sql`](./Question_25.sql)** | Promotional Product Candidates | Querying discounted stock eligibility using compound criteria. |

---

### 4. DML: Data Updates & Modifications (Questions 26 – 35)
Demonstrates precise data modification with targeted `UPDATE` operations, parameterized conditions, and calculated adjustments.

| File | Scenario | Update Operation |
| :--- | :--- | :--- |
| **[`Question_26.sql`](./Question_26.sql)** | Correct Patient Contact Details | Updating specific row attributes using unique primary key matching. |
| **[`Question_27.sql`](./Question_27.sql)** | Department Transfers | Reassigning employee department records. |
| **[`Question_28.sql`](./Question_28.sql)** | Inflation & Price Adjustments | Percentage-based price bumps across catalog items. |
| **[`Question_29.sql`](./Question_29.sql)** | Delivery Fee Adjustments | Updating shipping costs conditional on order metrics. |
| **[`Question_30.sql`](./Question_30.sql)** | Membership Tier Upgrades | Upgrading loyalty program status based on customer metrics. |
| **[`Question_31.sql`](./Question_31.sql)** | Book Borrowing & Availability | Toggling library item availability flags upon checkout. |
| **[`Question_32.sql`](./Question_32.sql)** | Discretionary Bonus Allocation | Updating compensation based on departmental bonuses. |
| **[`Question_33.sql`](./Question_33.sql)** | Flight Departure & Schedule Status | Updating operational states (e.g., Delayed, On-Time, Cancelled). |
| **[`Question_34.sql`](./Question_34.sql)** | Role Promotions & Salary Revisions | Updating multiple columns simultaneously (`designation` and `salary`). |
| **[`Question_35.sql`](./Question_35.sql)** | Stock Inventory Reconciliation | Reconciling warehouse stock balances and restocking flags. |

---

### 5. Advanced Queries: Joins & Aggregations (Questions 36 – 45)
Advanced relational operations connecting normalized tables and synthesizing summary statistics.

| File | Technique / Focus | Description |
| :--- | :--- | :--- |
| **[`Question_36.sql`](./Question_36.sql)** | **INNER JOIN** | Correlating employees with their matching department records. |
| **[`Question_37.sql`](./Question_37.sql)** | **LEFT JOIN** | Fetching all customers along with their associated orders (preserving non-purchasers). |
| **[`Question_38.sql`](./Question_38.sql)** | **GROUP BY & COUNT** | Calculating headcount distributions grouped by department. |
| **[`Question_39.sql`](./Question_39.sql)** | **GROUP BY, COUNT & HAVING** | Filtering aggregated groups to highlight departments with specific headcount minimums. |
| **[`Question_40.sql`](./Question_40.sql)** | **GROUP BY & SUM** | Computing gross sales volumes aggregated per product category. |
| **[`Question_41.sql`](./Question_41.sql)** | **GROUP BY, AVG & HAVING** | Calculating departmental average salaries with conditional minimum thresholds. |
| **[`Question_42.sql`](./Question_42.sql)** | **RIGHT JOIN** | Ensuring all departments appear in output even if no staff are currently assigned. |
| **[`Question_43.sql`](./Question_43.sql)** | **LEFT JOIN, COUNT & SUM** | Summarizing customer lifetime purchase counts and total spend. |
| **[`Question_44.sql`](./Question_44.sql)** | **INNER JOIN, GROUP BY & HAVING** | Reporting department-level sales revenue filtered by performance goals. |
| **[`Question_45.sql`](./Question_45.sql)** | **FULL OUTER JOIN (MySQL Simulation)** | Emulating full outer join behavior via `UNION` of `LEFT JOIN` and `RIGHT JOIN`. |

---

## 🚀 How to Run the Scripts

These scripts are compatible with MySQL 8.0+, PostgreSQL, and other standard ANSI-SQL compliant RDBMS engines.

### Running with MySQL CLI
1. **Log in to MySQL:**
   ```bash
   mysql -u your_username -p
   ```
2. **Create and select a database:**
   ```sql
   CREATE DATABASE IF NOT EXISTS practice_db;
   USE practice_db;
   ```
3. **Execute any query file:**
   ```bash
   mysql -u your_username -p practice_db < Question_01.sql
   ```
   *Or from within the MySQL prompt:*
   ```sql
   source Question_01.sql;
   ```

---

## 💡 Key Takeaways & Best Practices

- **Normalize First, Join When Needed**: Maintaining clean relational boundaries across tables prevents data redundancy while keeping queries flexible.
- **`WHERE` vs. `HAVING`**: Remember that `WHERE` filters individual rows *before* aggregation, whereas `HAVING` filters group summaries *after* `GROUP BY`.
- **Preserve Unmatched Rows Consciously**: Choose between `INNER JOIN` and outer joins (`LEFT` / `RIGHT` / `FULL`) based on whether unmatched master records must be included in your reports.

---
*Happy querying! Check through the individual SQL files to explore the exact query implementations.*
