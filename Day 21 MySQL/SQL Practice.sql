create table employee(
Id int primary key,
Name varchar(20) not null,
Gender varchar(1)
);

desc employee;

insert into employee(ID, NAME) values(2, 'Pavan'); 

Delete from employee where id = 2;

truncate employee;

select * from employee;

update employee set id=1 where id =2;

alter table employee
add column lastname varchar(20);

alter table employee
rename column name to firstname;

Drop table employee;