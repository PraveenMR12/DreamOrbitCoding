create database addressbookservice;

use addressbookservice;
create table AddressBook(
	id int primary key,
    fname varchar(20) not null,
    lastName varchar(20),
    address varchar(20),
    city varchar(20),
    state varchar(20),
    zip int,
    phoneNumber long,
    email varchar(30)
    );
    
insert into addressbook values(1,'Praveen','Malavalli','Banasankari','Bangalore','Karnataka',560070,9380708961,'praveen@gmail.com'),(2,'Pavan','Malavalli','Banasankari','Bangalore','Karnataka',560070,9686161426,'pavan@gmail.com'),(3,'Ranjitha', 'Malavalli','Mysore Road','Bangalore','Karnataka',576788,8762425415,'Ranjitha@gmail.com'),(4,'Vivek','Malavalli','Kadooru','Chikkmangalore','Karnataka',587878,7760398912,'vivek@gmail.com');
insert into addressbook values (5, 'Haran', 'Malavalli', 'karooru', 'Sagar', 'Karnataka', 574122, 943413311, 'haran@gmail.com');

select * from addressbook;

update addressbook set PhoneNumber = 7760391982 where id = 4;

DELETE FROM addressbook WHERE FIRSTNAME = 'HARAN';

select * from addressbook where city = 'Bangalore';

select count(*) from addressbook where city = 'Bangalore';

select FName from addressbook order by city asc;
select FName from addressbook order by city desc;

alter table addressbook add column name varchar(20);
alter table addressbook add column type varchar(20);

insert into addressbook(id, fname, lastname,address, city, state, zip, phonenumber,email, name) values (6, 'Pooja', 'kodase', 'Aynur Gate', 'Shivamogga', 'Karnataka', 574122, 85444545, 'pooja@gmail.com', 'Pooja Kodase');

Create table relation_type(
	type_id int primary key,
    type varchar(20)
    );
    
update addressbook set type = 'Brother' where id in (2,4,5);
update addressbook set type = 'Sister' where id in (3,6);
update addressbook set type = 'Myself' where id in (1);

insert into relation_type values(1, 'Brother'), (2, 'sister');

select a.fname
from
	addressbook a
inner join relation_type r on
	a.type = r.type;
    
select count(*) as EntryCount
from
	addressbook a
inner join relation_type r on
	r.type = a.type
group by
	city;

select *
from
	addressbook a
inner join relation_type r on
	a.type = r.type
order by
	fname;

-- drop table addressbook;
-- drop table relation_type;
