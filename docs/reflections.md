# Grupp 8:as gemensamma reflektioner.

# Group reflections

### Gruppmedlemmar:
Petra Andreasson  
Cherry Gallevo  
Per Nordenbrink  
Osman Sheikh

Gruppuppgiften handlade om att skriva ett enkelt bibliotekssystem med JDBC eller Hibernate. Bibliotekssystemet använde Java som klient och körde mot Docker/MySQL.

### Strategi
Vi har träffats runt 3 timmar dagligen sen 24/10 och de flesta har deltagit vid varje möte. Osman anslöt sig till vårt team lite senare, men kom in fint i teamet. Stämningen har hela tiden varit god, hjälpsam och gruppens medlemmar har varit engagerade även om vi inte kunnat jobba med uppgifterna samtidigt pga olika livssituationer.
Att stämma av och planera arbetet tog mycket av den gemensamma tiden. Själva kodandet gjorde var och en på egen kammare när det passade bäst. Kommunikation skedde via teams under dygnens övriga timmar och vi försökte hjälpa varandra där.

### Planering
Vi kom igång bra tillsammans och var snabba med att skapa ett Trello-board, fixa med fork, clone och brancher redan på fredagen 24/10. Vi skissade också på Db-designen och vi beslutade oss för en extra medlems-tabell/entitet för att nå VG-nivån (gemensamt beslut att satsa på VG). Per tog på sig att skapa ER-diagrammet enligt vad gruppen kommit fram till och gjort en grov skiss av.

### Tillvägagångssätt
I början av första utvecklingsveckan beslutade vi enhälligt att köra på JDBC-spåret, dels för att vi ville öva lite mer på det innan vi lämnade det för gott, dels för att vi kände att det blev tight med tid att lära oss Hibernate tillräckligt för att hinna implementera grupparbetet utan att stressa. Vi skapade tasks i boarden för de initiala uppgifterna som var att skapa modeller, interfaces samt implementera dessa för alla entiteter. Vi tog på oss var sin entitet. Petra fick Book, Per fick Author och Cherry fick Loan. Osman kom med i gruppen och fick den entitet som var kvar, Member. Sen kämpade vi på med våra klasser och metoder. Sista veckan bestämde vi oss för hur vi skulle knyta ihop säcken, att vi skulle använda oss av samma koncept i menystrukturen som i spelet vi gjorde som tidigare inlämningsuppgift, med en Meny-klass som skulle hålla menyn med alternativ och hantering av valen. Var och en av oss fick i uppgift att skapa en klass per entitet som affärslogik för att utföra de olika valen i menyn mha CRUD-metoderna. Det var en bra diskussion kring detta.  
En bit in i arbetet kom vi underfund med att vissa entiteter var mer komplexa än andra och samarbetet kring att få det klart i tid blev en utmaning, vissa av oss fick dra lite större lass än planerat.
Mergar av brancher till main började i hyfsad tid och flöt på över förväntan, men de sista gjordes i senste laget för att behålla lugnet.

### Reflektion 
Det är en utmaning att jobba i grupp där man har olika ambition och arbets/studie-tider. Vi har verkligen haft bra stämning och alla har varit engagerade, men det hade inte skadat om vi hade jobbat mer tillsammans än vi gjorde, dvs kodat tillsammans.
Vi har försökt hålla arbetet till dagtid veckodagar, men pga olika omständigheter har inte alla kunnat lägga mesta tiden då, utan behövt sitta på kvällar och helger
Uppgiften i sig var faktiskt inte så svår, men att göra den tillsammans tog ganska mycket tid.
Det blir mycket repetion av kod med JDBC och lätt att det blev fel med SQL-strängarna. Det blev rätt besvärligt med JOINs och resultatet av dem. Tur att det inte var fler entiteter än det var :-) 

