# Write your MySQL query statement below
-- UPDATE Salary 
-- SET sex = CASE
--     WHEN sex = 'm' THEN 'f'
--     ELSE 'm'
-- END;

-- UPDATE Salary SET sex = CHAR(ASCII('f') + ASCII('m') - ASCII(sex));

UPDATE Salary SET sex = CHAR(ASCII(sex) ^ ASCII('f') ^ ASCII('m'));