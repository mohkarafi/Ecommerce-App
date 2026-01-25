-- Insert new categories
INSERT INTO public.category (id, name, description)
VALUES
    (nextval('category_seq'), 'Telephones', 'Smartphones and mobile phones'),
    (nextval('category_seq'), 'Watches', 'Smart watches and traditional watches'),
    (nextval('category_seq'), 'iPads', 'Apple tablets and accessories'),
    (nextval('category_seq'), 'PC', 'Desktop and laptop computers');


-- Products for 'Telephones'
INSERT INTO public.product (id, available_quantity, description, name, price, category_id)
VALUES
    (nextval('product_seq'), 50, 'Latest Android smartphone', 'Android Phone 1', 699.99, (SELECT id FROM category WHERE name = 'Telephones')),
    (nextval('product_seq'), 30, 'Latest iPhone model', 'iPhone 1', 999.99, (SELECT id FROM category WHERE name = 'Telephones')),
    (nextval('product_seq'), 20, 'Budget-friendly smartphone', 'Budget Phone 1', 199.99, (SELECT id FROM category WHERE name = 'Telephones'));

-- Products for 'Watches'
INSERT INTO public.product (id, available_quantity, description, name, price, category_id)
VALUES
    (nextval('product_seq'), 40, 'Smart watch with fitness tracking', 'Smart Watch 1', 199.99, (SELECT id FROM category WHERE name = 'Watches')),
    (nextval('product_seq'), 35, 'Luxury analog watch', 'Luxury Watch 1', 499.99, (SELECT id FROM category WHERE name = 'Watches'));

-- Products for 'iPads'
INSERT INTO public.product (id, available_quantity, description, name, price, category_id)
VALUES
    (nextval('product_seq'), 25, 'iPad Pro 11-inch', 'iPad Pro 11', 799.99, (SELECT id FROM category WHERE name = 'iPads')),
    (nextval('product_seq'), 30, 'iPad Mini', 'iPad Mini', 499.99, (SELECT id FROM category WHERE name = 'iPads'));

-- Products for 'PC'
INSERT INTO public.product (id, available_quantity, description, name, price, category_id)
VALUES
    (nextval('product_seq'), 15, 'Gaming desktop PC', 'Gaming PC 1', 1499.99, (SELECT id FROM category WHERE name = 'PC')),
    (nextval('product_seq'), 10, 'Ultrabook laptop', 'Ultrabook Laptop 1', 1199.99, (SELECT id FROM category WHERE name = 'PC')),
    (nextval('product_seq'), 20, 'All-in-one desktop PC', 'All-in-One PC 1', 899.99, (SELECT id FROM category WHERE name = 'PC'));
