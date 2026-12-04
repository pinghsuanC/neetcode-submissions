-- Write your query below
--  find salespeople who have never made sales to a specific company.
-- need
-- sales person that made no sales
-- names of them of a specific company "CRIMSON"
-- any order

SELECT sp.name FROM sales_person sp
WHERE sp.sales_id NOT IN (
    SELECT o.sales_id FROM orders o
    JOIN company c ON c.com_id = o.com_id
    WHERE c.name = 'CRIMSON'
)
