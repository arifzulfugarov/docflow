-- Docflow seed data
INSERT INTO customers (full_name, email, customer_type)
VALUES ('Anna Kovacs', 'anna@email.com', 'INDIVIDUAL');

INSERT INTO documents (customer_id, document_type, title, payload_json, status)
VALUES (
    1,
    'ADDRESS_CHANGE',
    'Address change request',
    '{"oldAddress":"12 Main Street","newAddress":"45 River Road"}',
    'DRAFT'
);