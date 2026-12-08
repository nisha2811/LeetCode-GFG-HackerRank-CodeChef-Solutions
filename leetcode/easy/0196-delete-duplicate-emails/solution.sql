-- # Write your MySQL query statement below
-- DELETE p from person p, person p1
-- where  p.email = p1.email and p.id>p1.id;

DELETE p1 FROM Person p1
JOIN Person p2
ON p1.email = p2.email
AND p1.id > p2.id;