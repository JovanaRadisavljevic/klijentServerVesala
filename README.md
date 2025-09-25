# Vesala — Kako se igra

Ovo je igra vešala (Hangman) implementirana kao klijent–server aplikacija u Javi.  
Igra se pokreće tek kada se prijave **dva igrača**.

---

## Pravila igre

1. **Start igre**  
   - Server nasumično bira jednu reč dužine 5 slova.  
   - Tek kada su prijavljena oba klijenta, server dopušta start i šalje poruku *„Počela igra“*.

2. **Pogađanje**  
   - Svaki igrač ima **10 pokušaja**.  
   - Na potezu unosi jedno slovo i šalje serveru.  
   - Ako se slovo nalazi u reči, otkriva se na svim pozicijama.  
   - Ako je slovo već korišćeno, prikazuje se poruka *„Izabrano slovo je već korišćeno“*.  
   - Ako igrač potroši svih 10 pokušaja, dobija poruku *„Nemate više prava na pogađanje“*.

3. **Kraj igre i pobednik**  
   - Igra se završava u jednom od sledećih slučajeva:
     - **Oba igrača potroše svih 10 pokušaja** → pobedio je **RACUNAR**.  
     - **Jedan igrač pogodi svih 5 slova** → pobednik je taj igrač (*IGRAC_1* ili *IGRAC_2*).  
     - **Oba igrača zajedno popune celu reč (5 pogođenih slova ukupno)** → poredi se broj pogođenih:
       - Veći broj pogodaka → pobednik je taj igrač.  

---

## Ukratko

- 2 igrača se prijavljuju.  
- Server bira reč od 5 slova.  
- Igrači naizmenično pogadjaju po jedno slovo.  
- Svako ima 10 pokušaja.  
- Pobeda je moguća pogadjanjem svih slova ili većim brojem pogođenih.  
- Ako niko ne uspe → računar pobeđuje.
