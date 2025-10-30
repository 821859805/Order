INSERT INTO properties (id, name, address) VALUES (1, 'Sunrise Apartments', '123 Main St');
INSERT INTO properties (id, name, address) VALUES (2, 'Lakeside Villas', '45 Lake Rd');

INSERT INTO units (id, property_id, number, bedrooms, bathrooms, rent) VALUES
  (1, 1, '1A', 2, 1, 1200),
  (2, 1, '2B', 3, 2, 1800),
  (3, 2, '101', 1, 1, 900);

INSERT INTO tenants (id, name, email, phone, unit_id) VALUES
  (1, 'Alice Chen', 'alice@example.com', '555-1001', 1),
  (2, 'Bob Li', 'bob@example.com', '555-1002', 2);

INSERT INTO work_orders (id, unit_id, description, status, createdAt) VALUES
  (1, 1, 'Leaky faucet', 'OPEN', CURRENT_TIMESTAMP());

INSERT INTO payments (id, tenant_id, amount, date) VALUES
  (1, 1, 1200, CURRENT_DATE());
