-- ===============================
-- DATOS DE PRUEBA - DELIVERY MANAGEMENT
-- ===============================

-- ===============================
-- CUSTOMERS (Clientes)
-- ===============================
INSERT INTO customers (name, email, phone, active, created_at) VALUES
('Juan Pérez', 'juan.perez@email.com', '+51987654321', true, CURRENT_TIMESTAMP),
('María González', 'maria.gonzalez@email.com', '+51987654322', true, CURRENT_TIMESTAMP),
('Carlos Rodríguez', 'carlos.rodriguez@email.com', '+51987654323', true, CURRENT_TIMESTAMP),
('Ana Martínez', 'ana.martinez@email.com', '+51987654324', true, CURRENT_TIMESTAMP),
('Luis Fernández', 'luis.fernandez@email.com', '+51987654325', true, CURRENT_TIMESTAMP);

-- ===============================
-- DELIVERY ADDRESSES (Direcciones de Entrega)
-- ===============================
INSERT INTO delivery_addresses (street, number, city, state, zip_code, reference, latitude, longitude, created_at) VALUES
('Av. Javier Prado Este', '4200', 'Lima', 'Lima', '15036', 'Edificio azul, piso 5, depto 503', -12.0897, -77.0282, CURRENT_TIMESTAMP),
('Calle Los Álamos', '456', 'Lima', 'Lima', '15048', 'Casa blanca con portón negro', -12.1235, -77.0321, CURRENT_TIMESTAMP),
('Jr. Larco', '789', 'Lima', 'Lima', '15074', 'Frente al parque Kennedy', -12.1198, -77.0280, CURRENT_TIMESTAMP),
('Av. Brasil', '1520', 'Lima', 'Lima', '15082', 'Esquina con Av. Bolivia, local comercial', -12.0697, -77.0544, CURRENT_TIMESTAMP),
('Calle San Martín', '320', 'Callao', 'Callao', '07001', 'Casa de dos pisos, reja verde', -12.0465, -77.1181, CURRENT_TIMESTAMP);

-- ===============================
-- PRODUCTS (Productos)
-- ===============================
INSERT INTO products (name, description, price, stock, category, available, created_at) VALUES
-- Pizzas
('Pizza Margherita', 'Pizza clásica con tomate, mozzarella y albahaca fresca', 29.90, 50, 'Pizza', true, CURRENT_TIMESTAMP),
('Pizza Pepperoni', 'Pizza con generosa cantidad de pepperoni y queso mozzarella', 34.90, 45, 'Pizza', true, CURRENT_TIMESTAMP),
('Pizza Hawaiana', 'Pizza con jamón, piña y queso derretido', 32.90, 40, 'Pizza', true, CURRENT_TIMESTAMP),
('Pizza Cuatro Quesos', 'Combinación de mozzarella, parmesano, gorgonzola y provolone', 39.90, 30, 'Pizza', true, CURRENT_TIMESTAMP),

-- Hamburguesas
('Hamburguesa Clásica', 'Carne de res, lechuga, tomate, cebolla y salsa especial', 24.90, 60, 'Hamburguesa', true, CURRENT_TIMESTAMP),
('Hamburguesa BBQ', 'Carne de res con tocino, queso cheddar y salsa BBQ', 27.90, 55, 'Hamburguesa', true, CURRENT_TIMESTAMP),
('Hamburguesa Doble', 'Doble carne, doble queso, lechuga y tomate', 32.90, 40, 'Hamburguesa', true, CURRENT_TIMESTAMP),

-- Bebidas
('Coca Cola 1.5L', 'Bebida gaseosa sabor cola', 7.50, 100, 'Bebida', true, CURRENT_TIMESTAMP),
('Inca Kola 1.5L', 'Bebida gaseosa sabor dorado', 7.50, 100, 'Bebida', true, CURRENT_TIMESTAMP),
('Agua Mineral 600ml', 'Agua mineral sin gas', 3.50, 150, 'Bebida', true, CURRENT_TIMESTAMP),

-- Postres
('Cheesecake', 'Tarta de queso con base de galleta', 15.90, 25, 'Postre', true, CURRENT_TIMESTAMP),
('Brownie con Helado', 'Brownie de chocolate caliente con helado de vainilla', 12.90, 30, 'Postre', true, CURRENT_TIMESTAMP),
('Tiramisú', 'Postre italiano con café y mascarpone', 16.90, 20, 'Postre', true, CURRENT_TIMESTAMP);

-- ===============================
-- ORDERS (Pedidos)
-- ===============================
INSERT INTO orders (customer_id, delivery_address_id, status, total_amount, delivery_fee, payment_method, order_date, created_at) VALUES
-- Pedido 1: Juan Pérez
(1, 1, 'PENDING', 72.30, 5.00, 'TARJETA', CURRENT_TIMESTAMP - INTERVAL '2 hours', CURRENT_TIMESTAMP - INTERVAL '2 hours'),

-- Pedido 2: María González
(2, 2, 'CONFIRMED', 95.70, 5.00, 'EFECTIVO', CURRENT_TIMESTAMP - INTERVAL '1 hour', CURRENT_TIMESTAMP - INTERVAL '1 hour'),

-- Pedido 3: Carlos Rodríguez
(3, 3, 'IN_PREPARATION', 53.30, 5.00, 'TARJETA', CURRENT_TIMESTAMP - INTERVAL '30 minutes', CURRENT_TIMESTAMP - INTERVAL '30 minutes'),

-- Pedido 4: Ana Martínez
(4, 4, 'IN_DELIVERY', 115.60, 5.00, 'TRANSFERENCIA', CURRENT_TIMESTAMP - INTERVAL '3 hours', CURRENT_TIMESTAMP - INTERVAL '3 hours'),

-- Pedido 5: Luis Fernández
(5, 5, 'DELIVERED', 44.80, 5.00, 'EFECTIVO', CURRENT_TIMESTAMP - INTERVAL '5 hours', CURRENT_TIMESTAMP - INTERVAL '5 hours');

-- ===============================
-- ORDER ITEMS (Items de Pedidos)
-- ===============================
-- Items del Pedido 1 (Juan Pérez)
INSERT INTO order_items (order_id, product_id, quantity, unit_price, subtotal, observations) VALUES
(1, 1, 1, 29.90, 29.90, 'Sin cebolla por favor'),
(1, 5, 1, 24.90, 24.90, 'Término medio'),
(1, 8, 1, 7.50, 7.50, NULL);

-- Items del Pedido 2 (María González)
INSERT INTO order_items (order_id, product_id, quantity, unit_price, subtotal, observations) VALUES
(2, 2, 2, 34.90, 69.80, 'Extra queso en ambas'),
(2, 11, 1, 15.90, 15.90, NULL);

-- Items del Pedido 3 (Carlos Rodríguez)
INSERT INTO order_items (order_id, product_id, quantity, unit_price, subtotal, observations) VALUES
(3, 6, 1, 27.90, 27.90, 'Sin pepinillos'),
(3, 9, 1, 7.50, 7.50, NULL),
(3, 12, 1, 12.90, 12.90, 'Helado aparte');

-- Items del Pedido 4 (Ana Martínez)
INSERT INTO order_items (order_id, product_id, quantity, unit_price, subtotal, observations) VALUES
(4, 4, 2, 39.90, 79.80, NULL),
(4, 10, 2, 3.50, 7.00, NULL),
(4, 13, 1, 16.90, 16.90, 'Con café extra fuerte');

-- Items del Pedido 5 (Luis Fernández)
INSERT INTO order_items (order_id, product_id, quantity, unit_price, subtotal, observations) VALUES
(5, 3, 1, 32.90, 32.90, 'Piña en rodajas pequeñas'),
(5, 8, 1, 7.50, 7.50, NULL);

