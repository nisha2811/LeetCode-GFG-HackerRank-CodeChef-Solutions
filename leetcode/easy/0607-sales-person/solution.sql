# Write your MySQL query statement below
SELECT s1.name FROM SalesPerson s1
WHERE s1.sales_id NOT IN(
    SELECT s2.sales_id FROM SalesPerson s2
    JOIN Orders o ON s2.sales_id = o.sales_id
    JOIN Company c ON o.com_id = c.com_id 
    WHERE c.name = "RED"
);