# Write your MySQL query statement below
select e.name, B.bonus from Employee e
LEFT join Bonus b
on e.empId = b.empId
where bonus < 1000 OR bonus IS NULL;