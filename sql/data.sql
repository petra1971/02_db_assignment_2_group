DROP DATABASE library ;-- Radera library först (foreign key constraint)
SHOW DATABASES;

DROP TABLE Loan;
DESCRIBE TABLE Loan;
DROP TABLE Book;
-- SHOW TABLES;
DROP TABLE IF EXISTS Author;
-- SHOW TABLES;
-- DROP TABLE Member;
-- SHOW TABLES;

describe table Book;
describe table Author;
describe table Member;
describe table Loan;

INSERT INTO Author (name, birth_date, nationality)
VALUES ('Astrid Lindgren', '1930', 'Sweden');

INSERT INTO Book (author_id, title, isbn, pub_year)
VALUES ( 1, 'Rötter', '184728320983','1965');
select * from Book;

INSERT INTO Member (name, address, email, mobile)
VALUES ( 'Petra', 'Göteborg', 'petra@gagle.se', '089-347695');
select * from Member;

INSERT INTO Loan (member_id, book_id, loan_date, return_date )
VALUES ( 1, 1, '2025-10-30', '2025-10-31');
select * from Loan;
DELETE FROM Loan WHERE id = 1;

DELETE FROM Author;

DELETE FROM Loan WHERE id = 3;
DELETE FROM Book WHERE id > 0;
select * from Book;
select * from Author;

SELECT Book.title, Author.name as author, Book.isbn, Book.pub_year as published FROM Book LEFT JOIN Author ON Book.author_id = Author.id;
SELECT Book.title as title, Author.name as author, Book.isbn as isbn, Book.pub_year as published FROM Book LEFT JOIN Author ON Book.author_id = Author.id;

