-- ============================================================================
-- DEPI Graduation Project - Database Testing
-- SQL Queries for OpenCart Database Validation
-- ----------------------------------------------------------------------------
-- Target: OpenCart demo database (https://demo.opencart.com/) as referenced in
--         the project Test Plan. Table names follow the standard OpenCart
--         3.x / 4.x schema (prefix "oc_").
--
-- STATUS: None of these queries have been executed against a live database.
-- This file was produced in a sandboxed offline environment with no network
-- route to a MySQL/OpenCart instance. Every query below is written and ready
-- to run, but results in DB_Validation_Scenarios.xlsx are marked
-- "Not Executed" rather than fabricated. Run each section against a real
-- OpenCart DB and paste the Actual Result back into the tracking sheet.
--
-- SAFETY NOTE: Section 7 (CRUD Validation) contains INSERT/UPDATE/DELETE
-- statements. Run these ONLY against a disposable/test database, wrapped in
-- a transaction, never against production or the shared demo store.
-- ============================================================================


-- ============================================================================
-- 1. CUSTOMER QUERIES
-- ============================================================================

-- 1.1 Verify a specific customer record exists (maps to DB_TC_01)
SELECT customer_id, firstname, lastname, email, status
FROM oc_customer
WHERE email = 'test.user@example.com';

-- 1.2 Verify customer email uniqueness (maps to DB_TC_02)
SELECT email, COUNT(*) AS total
FROM oc_customer
GROUP BY email
HAVING COUNT(*) > 1;

-- 1.3 Verify all customer status flags are valid (0 = disabled, 1 = enabled) (DB_TC_03)
SELECT customer_id, status
FROM oc_customer
WHERE status NOT IN (0, 1);

-- 1.4 Verify default customer_group_id assigned at registration (DB_TC_04)
SELECT customer_id, customer_group_id
FROM oc_customer
WHERE email = 'test.user@example.com';

-- 1.5 Verify customer address is correctly linked (DB_TC_05)
SELECT a.address_id, a.customer_id, a.firstname, a.lastname, a.city, a.postcode
FROM oc_address a
JOIN oc_customer c ON a.customer_id = c.customer_id
WHERE c.email = 'test.user@example.com';

-- 1.6 (Extra) Verify no customer accounts share the same email in different case
SELECT LOWER(email) AS normalized_email, COUNT(*) AS total
FROM oc_customer
GROUP BY LOWER(email)
HAVING COUNT(*) > 1;


-- ============================================================================
-- 2. PRODUCT QUERIES
-- ============================================================================

-- 2.1 Verify product exists and is enabled (maps to DB_TC_06)
SELECT product_id, model, price, status
FROM oc_product
WHERE product_id = 42 AND status = 1;

-- 2.2 Verify product price shown on storefront matches DB (DB_TC_07)
SELECT p.product_id, pd.name, p.price
FROM oc_product p
JOIN oc_product_description pd ON p.product_id = pd.product_id
WHERE p.product_id = 42;

-- 2.3 Verify stock quantity for a product flagged Out of Stock in manual testing (DB_TC_08)
-- Related bug: "Add Out of Stock Product to Cart" (Nikon D300) - Manual_Test_Cases.xlsx > Cart
SELECT product_id, model, quantity, status
FROM oc_product
WHERE model LIKE '%Nikon D300%';

-- 2.4 Verify no product has a negative price or quantity (DB_TC_09)
SELECT product_id, price, quantity
FROM oc_product
WHERE price < 0 OR quantity < 0;

-- 2.5 (Extra) Verify products missing a description in the active store language
SELECT p.product_id
FROM oc_product p
LEFT JOIN oc_product_description pd
  ON p.product_id = pd.product_id AND pd.language_id = 1
WHERE pd.product_id IS NULL;


-- ============================================================================
-- 3. CATEGORY QUERIES
-- ============================================================================

-- 3.1 Verify every product belongs to at least one category (maps to DB_TC_10)
SELECT p.product_id
FROM oc_product p
LEFT JOIN oc_product_to_category ptc ON p.product_id = ptc.product_id
WHERE ptc.category_id IS NULL;

-- 3.2 Verify a top-nav category exists and is enabled (maps to DB_TC_11)
-- e.g. "Cameras", "Laptops & Notebooks", "Phones & PDAs" from Manual_Test_Cases.xlsx > homepage
SELECT c.category_id, cd.name, c.status
FROM oc_category c
JOIN oc_category_description cd ON c.category_id = cd.category_id
WHERE cd.name = 'Cameras';

-- 3.3 (Extra) Verify no category is orphaned from a non-existent parent
SELECT category_id, parent_id
FROM oc_category
WHERE parent_id <> 0
  AND parent_id NOT IN (SELECT category_id FROM oc_category);


-- ============================================================================
-- 4. CART QUERIES
-- ============================================================================

-- 4.1 Verify a cart record is created after "Add to Cart" (maps to DB_TC_12)
SELECT cart_id, customer_id, product_id, quantity
FROM oc_cart
WHERE session_id = '<session_id>';

-- 4.2 Verify cart quantity update behavior, incl. quantity = 0 case (maps to DB_TC_13)
-- Related bug: "Update Quantity to Zero in Cart" - item was not removed on the UI
SELECT cart_id, product_id, quantity
FROM oc_cart
WHERE cart_id = <id>;

-- 4.3 (Extra) Verify no cart rows reference a product that no longer exists
SELECT ct.cart_id, ct.product_id
FROM oc_cart ct
LEFT JOIN oc_product p ON ct.product_id = p.product_id
WHERE p.product_id IS NULL;


-- ============================================================================
-- 5. ORDER QUERIES
-- ============================================================================

-- 5.1 Verify order created after successful guest checkout (maps to DB_TC_14)
SELECT order_id, email, total, order_status_id, date_added
FROM oc_order
WHERE email = 'john.smith@test.com'
ORDER BY date_added DESC
LIMIT 1;

-- 5.2 Verify order total = sum of line items + shipping (maps to DB_TC_15)
SELECT
    o.order_id,
    o.total,
    (SELECT SUM(op.total) FROM oc_order_product op WHERE op.order_id = o.order_id) + o.shipping_total AS calculated_total
FROM oc_order o
WHERE o.order_id = <id>;

-- 5.3 Verify order has a valid, non-zero order_status_id after confirmation (maps to DB_TC_16)
SELECT order_id, order_status_id
FROM oc_order
WHERE order_id = <id>;


-- ============================================================================
-- 6. ORDER PRODUCT QUERIES
-- ============================================================================

-- 6.1 Verify order-product line items reference valid products
SELECT op.order_product_id, op.order_id, op.product_id, op.quantity, op.price
FROM oc_order_product op
WHERE op.order_id = <id>;

-- 6.2 Verify quantity ordered matches quantity later deducted from stock (manual reconciliation)
SELECT op.product_id, SUM(op.quantity) AS total_ordered
FROM oc_order_product op
WHERE op.order_id = <id>
GROUP BY op.product_id;


-- ============================================================================
-- 7. CRUD VALIDATION  (run only in a disposable/test database, inside a transaction)
-- ============================================================================

-- 7.1 CREATE - insert then roll back a disposable customer record (maps to DB_TC_18)
START TRANSACTION;
INSERT INTO oc_customer (firstname, lastname, email, status, date_added)
VALUES ('QA', 'Tester', 'qa.tester@example.com', 1, NOW());
SELECT * FROM oc_customer WHERE email = 'qa.tester@example.com';
ROLLBACK;

-- 7.2 READ - basic existence check after (hypothetical) commit
SELECT * FROM oc_customer WHERE email = 'qa.tester@example.com';

-- 7.3 UPDATE - modify and verify a disposable test product (maps to DB_TC_19)
START TRANSACTION;
UPDATE oc_product SET price = 199.99 WHERE product_id = <test_product_id>;
SELECT product_id, price FROM oc_product WHERE product_id = <test_product_id>;
ROLLBACK;

-- 7.4 DELETE - remove a disposable test cart row and confirm removal (maps to DB_TC_20)
DELETE FROM oc_cart WHERE session_id = '<qa_test_session>';
SELECT * FROM oc_cart WHERE session_id = '<qa_test_session>';


-- ============================================================================
-- 8. DATA INTEGRITY CHECKS
-- ============================================================================

-- 8.1 Verify no orphaned order_product rows for deleted products (maps to DB_TC_21)
SELECT op.order_product_id
FROM oc_order_product op
LEFT JOIN oc_product p ON op.product_id = p.product_id
WHERE p.product_id IS NULL;

-- 8.2 Verify no NULL/empty customer emails (maps to DB_TC_22)
SELECT customer_id
FROM oc_customer
WHERE email IS NULL OR TRIM(email) = '';

-- 8.3 Negative test - lookup for a record that should not exist (maps to DB_TC_23)
SELECT * FROM oc_customer
WHERE email = 'this.email.does.not.exist@example.com';

-- 8.4 Verify referential integrity between orders and customers
SELECT o.order_id, o.customer_id
FROM oc_order o
LEFT JOIN oc_customer c ON o.customer_id = c.customer_id
WHERE o.customer_id <> 0 AND c.customer_id IS NULL;

-- ============================================================================
-- END OF FILE
-- ============================================================================
