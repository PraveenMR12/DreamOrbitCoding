use addressbook;

show tables;

select * from user;

select * from address;

select distinct(u.userName)
from user u
inner join address a on
a.users_userId =u.userId
where a.users_userId in
(select users_userId from address GROUP BY users_userId HAVING COUNT(*) > 1);

select *
from user u
left join address a on
a.users_userId =u.userId;

select *
from user u
right join address a on
u.userId = a.users_userId;

select u.userName
from user u
cross join address a on
a.users_userId =u.userId;
