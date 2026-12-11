# Ormspill (Swing/AWT, MVC)

Et slangespill i Java med grafisk grensesnitt i Swing/AWT, delt opp etter MVC-mønsteret (Model-View-Controller).

## Slik spilles det

- Brettet er 12 x 12 ruter. Slangen starter midt på brettet, og det ligger 10 skatter (`$`) tilfeldig fordelt.
- Slangen flytter seg ett steg hvert andre sekund. Styr den med knappene **Opp**, **Ned**, **Venstre** og **Hoyre**.
- Spiser slangen en skatt, blir den ett ledd lengre, og en ny skatt dukker opp på en ledig rute.
- Lengden på slangen vises i statusfeltet. Spillet er over (GAME OVER) når slangen treffer kanten eller seg selv.
- **Slutt** avslutter programmet.

## Struktur

| Fil | Rolle |
|---|---|
| `Slangespillet.java` | Startpunkt (`main`) |
| `Model.java` | Brettet, slangen, skattene og reglene |
| `View.java` | Swing-vinduet med rutenett, knapper og status |
| `Controller.java` | Kobler modell og visning, og flytter slangen i en egen tråd |

## Kjøre spillet

Krever en JDK og et skrivebordsmiljø. Det er ingen avhengigheter.

```bash
javac -d out *.java
java -cp out Slangespillet
```

## Kjente begrensninger

- Spillet kan ikke pauses eller startes på nytt uten å starte programmet på nytt.
- Det kan bare styres med knappene, ikke med piltastene.
