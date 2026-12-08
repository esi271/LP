# DSL per i promemoria v.1

L'obiettivo è che questo codice compili e funzioni:

```scala
val r = remind me "studiare Scala" in 2.hours
println(r)   // Reminder(studiare Scala, 120 minuti)
```

# Sviluppo

## Identifico pezzi:
- `remind` = oggetto
- `me` = metodo
- `"studiare Scala"` = argomento
- `in` = metodo
- `2.hours` = argomento
    - `2` = oggetto
    - `hours` metodo

L'alternanza è rispettata.

## Catena dei tipi:
- `remind me "studiare Scala" in 2.hours` -> `Reminder`
- `remind me "studiare Scala"` -> `ReminderBuilder`
- `object remind`

# DSL per i promeria v.2
Questa volta raccogliamo più promemoria in un blocco:

```scala
val lista = reminders {
  remind me "studiare" in 2.hours
  remind me "cena" in 5.hours
}
// lista contiene i due Reminder
```

# Sviluppo

## Identifico pezzi:
- `reminders` = oggetto con `apply` che prende una funzione
- resto uguale alla prima versione

L'alternanza è rispettata.

## Catena dei tipi:
- `reminders` object con metodo `apply` che restituisce una lista di `Reminder`
- La funzione però restituisce solanto solo l'ultima espressione, il metodo `in` deve avere un side effect in modo che, se è nel blocco, prima di restituire `Reminder` lo aggiunga alla lista.

# DSL per lo scontrino della spesa

Questa volta lo stato non sta in un `object` globale, ma viene passato esplicitamente al blocco.

```scala
val scontrino = carrello { c =>
  c contiene 3 x "pane" a 2.euro
  c contiene 1 x "latte" a 1.euro + 50.centesimi
  c sconto 10.percento
}
println(scontrino)   // Totale: 6,75 €
```

# Sviluppo

## Identifico pezzi:
- `carrello` = oggetto con `apply` che prende una funzione
- `c` istanza di classe
- `c.contiene(1).x("latte").a(1.euro + 50.centesimi)`

`+` e altri simboli hanno precedenza maggiore rispetto a metodi con le lettere.

## Catena dei tipi:
- `c.contiene(n)` -> `productBuilder`
- `productBuilder.x(tipo)` -> `productToAdd`
- `productToAdd.a(prezzo)` -> side effect che aggiunge a carrello