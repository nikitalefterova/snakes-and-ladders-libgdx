# 🐍 Snakes and Ladders – Namizna Igra 
### LibGDX projekt (Desktop + Android)

---

## Opis igre
**Snakes and Ladders** je klasična namizna igra, v kateri se igralci premikajo po oštevilčeni mreži od začetnega do končnega polja.  
Premikanje določa met kocke, posebna polja pa igralca premaknejo naprej (**lestev(ladder)**) ali nazaj (**kača(snake)**).  
Cilj igre je prvi doseči zadnje polje na plošči.

---

## Dinamika igre (Game Dynamics)
Dinamika opisuje, kaj igralec doživlja med igro.

- Igralci se izmenjujejo v potezah.
- Ob vsakem kliku/pritisku na gumb se izvede met kocke.
- Igralec se premakne za naključno število polj (1–6).
- Če igralec pristane na začetku **lestve**, se povzpne na višje polje.
- Če pristane na glavi **kače**, pade na nižje polje.
- Igra se nadaljuje, dokler en igralec ne doseže zadnjega polja.

Dinamika temelji na pričakovanju, sreči ter hitrem premikanju po plošči, kar ustvarja občutek napetosti in hkrati preprosto zabavno izkušnjo.

---

## Mehanika igre (Game Mechanics)
Mehanika opisuje pravila in logiko delovanja igre.

- **Met kocke**: naključna generacija števila med 1 in 6.
- **Premikanje**: položaj igralca se poveča za rezultat meta.
- **Posebna polja**:
    - *Lestve*: seznam parov (start → end) določi dvig.
    - *Kače*: seznam parov (start → end) določi padec.
- **Rob plošče**:  
  Če bi igralec presegel zadnje polje, ostane na istem mestu.
- **Zmaga**:  
  Prvi igralec, ki doseže končno polje, zmaga.

---

## Elementi igre (Game Elements)
To so gradniki, iz katerih je sestavljena igra:

- **Plošča** – mreža (10×10), oštevilčena od 1 do 100
- **Figura igralca** – vizualni token, ki označuje položaj igralca
- **Kocka** – UI gumb ali grafika, ki sproži naključni met
- **Kače in lestve** – par koordinat, ki določajo posebna polja
- **UI elementi** – gumbi, izpis poteze, prikaz zmagovalca
- **Zvoki** (opcijsko) – zvok meta in premikanja
- **Animacije** (opcijsko) – animirano premikanje figure po plošči

---

## Struktura projekta (LibGDX)
Projekt uporablja naslednje LibGDX module:

- **Desktop aplikacija**
- **Android aplikacija**
- **Scene2D UI**
- **Ashley ECS**
- **FreeType**
- **Tools**

---

