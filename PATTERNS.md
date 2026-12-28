# My patterns

## Git

- Start a task: `git switch main` → `git pull` → `git switch -c feature/xyz`
- Before every commit: `git add` → `git status` → `git diff --staged` → `git commit`
- staged ≠ committed ≠ pushed ≠ merged (check with git status + git log)

## Java

- IllegalArgumentException = bad input / IllegalStateException = object in wrong state
- When a test is red: "is the test asking for the right thing?"

## SQL

- Safety net: BEGIN → change → read the count → SELECT → COMMIT or ROLLBACK
- NULL: always IS NULL, never = NULL
- Fix data before adding a rule: find → fix → add rule
- Delete children before parents (order_items before orders)
- Anti-join: FROM what I list, LEFT JOIN what they might not have, WHERE that IS NULL
- `o.id` = which column to read; `AS order_id` = what to call it in the result
- Mixing AND / OR → always brackets

## Write the anti-join pattern from memory, for "customers who never ordered."

SELECT c.full_name
FROM customers c
LEFT JOIN orders o ON o.customer_id = c.id
WHERE o.id IS NULL;

## In a LEFT JOIN, why does a condition on the right-hand table belong in ON and not in WHERE?

-ON runs during the join; WHERE runs after it. A LEFT JOIN first fills the missing side with NULL, and then any WHERE
condition on that side (o.status <> ...) is unknown for those NULL rows, so it throws them away. The LEFT JOIN silently
becomes a plain JOIN.

## What does column reference "id" is ambiguous mean, and what's the habit that prevents it?

- "Ambiguous" is about input: in SELECT id, PostgreSQL can't tell which table's id you mean, so it refuses. The fix is
  the prefix: o.id. AS is something else, the output label. You saw both today, but they solve different problems:

o.id → which column to read (fixes "ambiguous")
AS order_id → what to call it in the result

## day 19 code (JOIN, GROUP BY, HAVING)

SELECT c.id AS customer_id,
c.full_name AS customer_name,
sum(oi.quantity * oi.unit_price) AS total_spend
FROM customers c
JOIN orders o ON c.id = o.customer_id
JOIN order_items oi ON o.id = oi.order_id
WHERE o.status IN ('PAID', 'SHIPPED', 'DELIVERED')
GROUP BY c.id, c.full_name
HAVING sum(oi.quantity * oi.unit_price) > 1500000
ORDER BY total_spend DESC;

## HAVING and WHERE

-WHERE run before GROUP BY to filter individual rows, HAVING run after GROUP BY and filter group

## you declare in SELECT then you have to use it in GROUP BY

## CTE and rank()

row_number() OVER (PARTITION BY c.id
ORDER BY o.created_at DESC, o.id DESC
) AS n

## Where cant you aggreate or thing in SELECT unless CTE

## Need one row per group → GROUP BY

Need every row, plus something about its group (rank, group total, share %) → window function

## Let's try a different picture. The index on created_at is like a list of all orders sorted by exact time:

2026-06-14 23:58:12
2026-06-15 00:03:41 ←┐
2026-06-15 09:17:05 │ all orders of 15 June are
2026-06-15 18:44:30 │ ONE BLOCK in the sorted list
2026-06-15 23:59:59 ←┘
2026-06-16 00:00:07
Version 2 asks: "give me everything from 15 Jun 00:00 up to (not including) 16 Jun 00:00." That's one block in the
sorted list. Jump to the start, read until the end. ✅ Fast.
Version 1 asks: "give me rows where date_trunc('day', created_at) equals 15 June." PostgreSQL treats date_trunc(...) as
a new, calculated value. The list is sorted by created_at, not by that calculated value, so it can't use the list. It
has to calculate date_trunc for all 2 million rows and compare each one. ❌

The rule again: keep the column "bare" on one side of the comparison (no function around it) and move the calculation to
the other side, as a range.

## Not quite. Use the phone book (sorted by last name, then first name):

WHERE order_id = 5 is like "everyone named Nguyễn": order_id is the first column, so all order_id = 5 rows are together.
✅ Yes, it helps.
WHERE product_id = 5 is like "everyone named An": product_id is the second column, so those rows are scattered. ❌ No.

## Don't write values computed outside the database; let it decide in one statement

HEAD

## SELECT stock FROM products WHERE sku ='SHOE-009' FORUPDATE;

## DriverManager ──getConnection──► Connection ──prepareStatement──► PreparedStatement ──executeQuery──► ResultSet

"dial the DB"                   "the open line"                   "the SQL to send"                  "the rows that come
back"

## Every method that reads from a database, in any Java project, follows the same 6 steps:

1. write the SQL
2. open a connection ┐
3. prepare the statement │ inside try (... ) so everything closes itself
4. execute it → ResultSet ┘
5. for each row (rs.next()): read columns → build a Java object
6. return it (Optional for "maybe one", List for "many")

## SELECT stock FROM products WHERE sku ='SHOE-009' FORUPDATE;

**origin/main**

## Java → HTTP

| In your Java code                    | HTTP status               |
|--------------------------------------|---------------------------|
| empty Optional                       | 404 Not Found             |
| IllegalArgumentException (bad input) | 400 Bad Request           |
| IllegalStateException (wrong state)  | 409 ConflictS             |
| any unexpected exception             | 500 Internal Server Error |

## Status code families

| Family | Meaning                      | Common ones                                                                                                   |
|--------|------------------------------|---------------------------------------------------------------------------------------------------------------|
| 2xx    | ✅ success                   | 200 OK, 201 Created, 204 No Content                                                                           |
| 4xx    | ❌ the client made a mistake | 400 Bad Request (invalid data), 401 (not logged in), 403,  404 Not Found,409 Conflict, 405 Method Not Allowed |
| 5xx    | 💥 the server failed         | Internal Server Error (a bug, the database is down…)                                                          |

## Why /products?category=giay-dep and not /products/giay-dep?

The path names one specific thing. /products/SHOE-009 = "the product whose SKU is SHOE-009." So /products/giay-dep would
mean "the product whose SKU is giay-dep", which doesn't exist.
A category isn't a product. It's a filter on the list of products. Filters go in the query: /products?category=giay-dep.
And query parameters combine freely, which paths can't do:
/products?category=giay-dep&maxPrice=500000&sort=price&page=2

That's Day 16's WHERE, ORDER BY and OFFSET, written as a URL.

## @RestController (on the class)

-"Spring, this class handles web requests, and whatever its methods return should be sent back as JSON." Without it,
Spring ignores the class: no URLs, nothing.

## @GetMapping("/api/health")

-"When a GET request arrives at /api/health, run this method." It's the connection between a URL (yesterday's API table)
and your Java code. A POST to the same URL doesn't match, hence the 405.

## @Value("${spring.application.name}")

-"Spring, when you create this object, fill in this parameter with the value of spring.application.name from
application.properties." ${...} means "look up this setting." That's why changing the properties file changed the JSON
without touching Java.

## Flyway migrations

- Location: src/main/resources/db/migration/ (NOT project-root db/)
- Name: V<number>__<description>.sql (TWO underscores)
- Schema change = new file. Never type ALTER in psql. Never edit an applied file.
- Mistake in an applied migration → write the next V with the fix.
- Existing DB without history → baseline-on-migrate + baseline-version
- Test: empty DB + run app → must build everything from files alone

| Flyway says                  | Meaning                                        |
|------------------------------|------------------------------------------------|
| No migrations found (WARN)   | wrong folder / name → nothing runs             |
| syntax error ... rolled back | fix the file, rerun (no history row)           |
| checksum mismatch            | someone edited an applied file → undo the edit |
| already exists               | change was made by hand AND by migration       |

## REST CRUD pattern (Controller → Service → Repository)

| Action | Method               | Success               | Failure                      |
|--------|----------------------|-----------------------|------------------------------|
| list   | GET /things          | 200 + [] if empty     | none                         |
| one    | GET /things/{key}    | 200                   | 404                          |
| create | POST /things         | 201 + Location + body | 409 duplicate                |
| update | PUT /things/{key}    | 200                   | 404                          |
| delete | DELETE /things/{key} | 204                   | 404, 409 if still referenced |

- Entity = table row (internal). Response record = what clients see. Request record = what clients send.
- Exception → status: empty Optional → 404, IllegalState / DataIntegrityViolation → 409, uncaught → 500
- Check-then-act isn't safe → the DB constraint is the real guard
- Before `git switch -c`: `git switch main` + `git pull`. Pushed ≠ merged.

## Valid

- @Valid make java check every @ and report all the error at once while the database stop at first error it see.