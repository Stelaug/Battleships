# Battleships

Et Battleships-spill utviklet i Java og JavaFX som gruppeprosjekt (3. semester, NTNU). Dette repoet er re-pushet som én commit da det opprinnelige repoet (med full commit-historikk fra utviklingen) lå på NTNU sin GitHub-org og ble slettet etter kursslutt.

## Teknologi
Java, JavaFX

## Om prosjektet
Åpen oppgave med krav om Java/JavaFX. Utviklet over tre uker i par, med faser for grunnstruktur, lagring/filhåndtering, og testing.

## Min rolle
Ansvarlig for det meste av koden og prosjektets skjelett/arkitektur.
Partner satte opp JavaFX-grensesnittet.

## Teknisk utfordring
JavaFX-komponenter er ikke serialiserbare, som gjorde lagring/lasting av spilltilstand vanskelig. Løste dette ved å konvertere knappene til et HashMap før lagring, og bygge dem opp igjen ved innlasting.

## Demonstrasjon
Spillet åpner med en liten forklaring av spillet i en tekstboks i midten, samt er "Player 1" fremhevet i grønn for å indikere at dette er spilleren som starter. Båtene vil bli automatisk plassert ut.
![Spillet ved oppstart](bilder/nyapnet.jpg)

Spillet vil indikere treff ved rød farge og bom ved mørk grå farge. i tillegg vil tekstboksen i midten vise "Hit" ved treff og "Nothing there" ved bom. Det er mulig å lagre spillets stilling, eller laste opp en gammel, når som helst.
![Spillet etter et par runder](bilder/pagaende.jpg)

Da spillet er over og en av partene har vunnet, vil den seirende spilleren bli fremhevet i blått og tekstboksen i midten vil si hvilken spiller som har vunnet. Det er da mulig å starte et nytt spill ved å trykke på start knappen, eller laste inn et tidligere spill.
![Et ferdig spill](bilder/ferdig.jpg)