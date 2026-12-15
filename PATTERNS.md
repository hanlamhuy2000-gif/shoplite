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