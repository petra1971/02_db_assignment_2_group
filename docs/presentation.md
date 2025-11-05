---
marp: true
---

# Titel 1

## Titel 2

### Titel 3

Brödtext: Kod från letionerna

_Kursiv text med tailing whitespace_  
*Kursiv text*

__Fet text med tailing dvs 2 whilespace__  
**Fet text**

- lista
- lista
- lista

---

* lista
* lista
* lista

# Bibliotekssystem

**Grupp 1: ** Petra Andreasson, Cherry Gallevo, Per Nordenbrink och Osman Sheikh  
**Datum: ** 2025-11-05  
**Teknik: ** JDBC + MySQL

---

## Agenda

- ER-diagram
- Tekniska val
- Demo
- Projektstruktur
- Kod
- Reflektion
- Frågor

---

## ER-diagram

![ER-diagram](img/database.png)

---

## Tekniska val
- Docker: teamet får samma miljö och DB-version med gemensam docker-compose. 
- MySQL: webbapplikation, många samtidiga användare, hög prestanda för läs/skriv, olika användar-behörighet
- JDBC - pga enkel applikation med få tabeller + hög inlärningskurva med Hibernate
---

## Demo - Per
- Author
- Loan?
---

## Demo - Osman
- Member
---

## Demo - Petra
 - Book
---

## Projektstruktur

![ER-diagram](img/structure.jpg)

---

## Intressanta koddelar

---

## Reflektion
- Utmaning att arbeta i en grupp vars medlemmar inte känner varandra och inte är tillgängliga samtidigt
- Vi lyckade göra en bra planering av arbetet men uppdelning av uppgifterna blev lite ojämna och pga tidsbrist blev det snedbelasning av arbetsbördan och stress
- Lättare än väntat med git branching, mergar etc
---

## Tack!
**Frågor?**

---