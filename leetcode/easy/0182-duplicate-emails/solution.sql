# Write your MySQL query statement below
-- SELECT email AS Email
-- FROM Person
-- GROUP BY email
-- HAVING COUNT(*) > 1;

SELECT DISTINCT 
    p.email as Email
FROM Person p

JOIN Person q
    ON p.email = q.email
    AND p.id != q.id;