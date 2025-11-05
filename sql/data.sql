
-- PERS DATA:
-- Infoga författare
INSERT INTO Author (Name, Birth_Date, Nationality)
VALUES
  ('JK Rowling', 1965, 'brittisk'),
  ('Astrid Lindgren', 1907, 'svensk'),
  ('Olov Svedeid', 1932, 'svensk'),
  ('Jimmie Åkesson', 1979, 'svensk'),
  ('Leif GW Persson', 1945, 'svensk'),
  ('Gellert Tamas', 1963, 'svensk');

-- Infoga böcker med rätt author_id
INSERT INTO Book (Author_Id, Title, ISBN, Pub_Year)
VALUES
  ((SELECT Id FROM Author WHERE Name = 'Olov Svedeid'), 'Mor är ingen häxa', 9789172213278, 1979),
  ((SELECT Id FROM Author WHERE Name = 'Olov Svedeid'), 'Slottet brinner', 9789119570512, 1995),
  ((SELECT Id FROM Author WHERE Name = 'JK Rowling'), 'Harry Potter och De vises sten', 9789129671742, 2001),
  ((SELECT Id FROM Author WHERE Name = 'JK Rowling'), 'Harry Potter och dödsrelikerna', 9789129723939, 2019),
  ((SELECT Id FROM Author WHERE Name = 'Astrid Lindgren'), 'Emil i Lönneberga', 9789129671292, 1981),
  ((SELECT Id FROM Author WHERE Name = 'Astrid Lindgren'), 'Pippi firar sin födelsedag', 9789129721607, 2020),
  ((SELECT Id FROM Author WHERE Name = 'Jimmie Åkesson'), 'Satis Polito', 9789113016618, 2019),
  ((SELECT Id FROM Author WHERE Name = 'Leif GW Persson'), 'Wille Vingmutter', 9789174297878, 2010),
  ((SELECT Id FROM Author WHERE Name = 'Leif GW Persson'), 'Gustavs grabb', 9789174297386, 2018),
  ((SELECT Id FROM Author WHERE Name = 'Gellert Tamas'), 'Lasermannen', 9789173878609, 2015);

 -- Infoga kund
 INSERT INTO Member (Name, Address, Email, Mobile)
 VALUES (
     'Per Nordenbrink',
     'Huggarvägen 32, 13740 Västerhaninge',
     'permobil80@outlook.com',
     '076-2059333'
 );
