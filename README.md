# Biblioteket, grupp 8

### Projektbeskrivning

Det här projektet är ett litet enklare bibliotekssystem, avsett för att registrera lån av böcker. Systemet innehåller relativt detaljerad information om böckerna, förutom boktitel kan man också få fram författare till boken, utgivningsår och ISBN. Dessutom finns det sökfunktioner, så man kan söka på tillgängliga böcker i biblioteket. Alltsammans sparas i tabellen Book som också kan visa en författare till boken. Rent tekniskt fungerar det så att tabellen har en främmande nyckel till tabellen Author som förutom författarens fullständiga namn innehåller information som nationalitet och födelseår.  

När biblioteket får nya böcker, lägger man till dessa i bibliotekssystemet. Då får man ange information om boken samt dess författare. Eftersom författare är lagrade i en fristående tabell, Author, måste dessa finnas registrerade i systemet innan man lägger till en ny bok. Även det gör man i bibliotekssystemet.  

För att kunna låna en bok måste man först registrera sig som kund, biblioteket vill förutom fullständigt namn ha adress, telefonnummer och e-postadress. När både kunden och boken är korrekt registrerade är det möjligt att låna boken, den funktionen nås från huvudmenyn. Det som behöver anges vid utlån är kund och boktitel, dessa kommer upp i menyer där man får välja registrerad och boktitel. Endast ej utlånade böcker är valbara. Därefter registreras lånet i tabellen Loan som innehåller lånehistorik. Loan består av två främmande nycklar, kunden och boken samt ett attribut loan_date som får en datumstämpel när lånet registreras. Attributet return_date lämnas tomt till dess att boken har återlämnats. Vid återlämning av bok sätts alltså en tidsstämpel i return_date.  

Med den informationen kan man avgöra huruvida en bok är utlånad eller ej.  

Alla dessa funktioner finner man i huvudmenyn, "Bibliotekssystem".  


### Setup-instruktioner  

Att köra projektet är enkelt, det räcker att köra metoden Main i klassen Main.java som ligger direkt under rot-mappen library (se mapp-struktur under src). Därifrån anropas LibraryMenu som leder dig vidare i programmet.  

### Team-medlemmar:

Petra Andreasson  
Per Nordenbrink  
Cherry Gallevo  
Osman Sheikh