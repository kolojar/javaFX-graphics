# Grafický editor obrázků – dokumentace

## Cíl projektu

Vytvořit jednoduchý grafický editor v JavaFX, který umí obrázek načíst nebo vygenerovat,
upravit ho filtry a výsledek uložit.

## Členové a rozdělení práce

| Člen | Část práce |
|------|------------|
| matkolo1 | hlavní okno a změna velikosti, menu, otevírání a ukládání, seznam filtrů, parametry, krok zpět, originál/upravený |
| LukasJarolim | práce s pixely, rozhraní filtrů, negativ, odstíny šedi, prahování, jas, kontrast, sépie, testy barevných filtrů |
| vundise | zrcadlení, otočení, pixelizace, rozmazání, ostření, emboss, generátor obrázků, UML, testy |

## UML Use Case

![Use Case diagram](use-case.svg)

## Popis filtrů

| Filtr | Parametr | Jak funguje |
|-------|----------|-------------|
| Negativ | – | každý barevný kanál se nahradí hodnotou 255 − původní |
| Odstíny šedi | – | vnímaný jas 0,299·R + 0,587·G + 0,114·B |
| Prahování | práh 0–255 | jas nad prahem je bílý, pod ním černý |
| Jas | −100 až 100 | ke všem kanálům se přičte hodnota |
| Kontrast | −100 až 100 | kanály se vzdálí od střední hodnoty 128 nebo se k ní přiblíží |
| Sépie | intenzita 0–100 % | míchá původní barvu s hnědým odstínem |
| Zrcadlení | – | prohodí levou a pravou stranu |
| Otočení o 90° | – | otočí po směru hodinových ručiček, prohodí šířku a výšku |
| Pixelizace | velikost bloku 2–50 | blok pixelů dostane svou průměrnou barvu |
| Rozmazání | poloměr 1–15 | průměr okolí, nejdřív vodorovně, pak svisle |
| Ostření | – | konvoluce maticí 3×3, zvýrazní rozdíly |
| Emboss | – | konvoluce maticí 3×3 s posunem 128, reliéf |

## Struktura kódu

- `image` – `PixelImage`, obrázek jako pole ARGB pixelů
- `filter` – rozhraní `Filter`, jeho potomci a seznam `FilterRegistry`
- `generate` – generátor obrázků
- `io` – načítání a ukládání souborů
- `model` – `EditorModel`: originál, aktuální obrázek a historie
- `ui` – okno aplikace a dialogy

Nový filtr stačí napsat jako třídu s rozhraním `Filter` a přidat do `FilterRegistry`,
v seznamu i v menu se objeví sám.
