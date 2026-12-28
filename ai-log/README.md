# Dziennik użycia AI

Dziennik prowadzi się na bieżąco, w trakcie pracy nad projektem, a nie dopiero przed oddaniem. Leży
w katalogu `ai-log/` repozytorium, wchodzi do oddawanej wersji i jest podstawą deklaracji wykorzystania AI.
Bieżącą dokumentację przewidują Wytyczne UG o AI w pracach dyplomowych (część II pkt 3), a zarządzenie
nr 109/R/26 pozwala prowadzącemu wymagać jej przy projektach (§ 5 ust. 2 pkt 4).

## Zasady

- Jeden wpis to jedna rozmowa albo jedna sesja z narzędziem AI, niezależnie od tego, ile plików się
  zmieniło. Plików w dzienniku się nie wypisuje, bo pokazuje je git.
- Commit z kodem, który powstał z udziałem AI, ma w opisie stopkę z numerem wpisu:

  ```bash
  git commit -m "Add GitHub login" -m "AI-Assisted: Claude Code, wpis 3"
  ```

  Stopki dodane przez agenta, np. `Co-Authored-By: Claude …`, zostawia się bez zmian.
- Zapis rozmowy to link do udostępnionej rozmowy albo plik w tym katalogu: eksport sesji agenta
  (w Claude Code polecenie `/export`) albo zrzuty ekranu w podkatalogu z numerem wpisu, np. `ai-log/03/`.
  Eksport przegląda się przed commitem, bo agent mógł w nim zapisać hasła albo klucze odczytane z plików
  projektu.
- Podpowiedzi w edytorze, np. GitHub Copilot, opisuje jeden wpis zbiorczy na cały projekt. Commity
  z samymi podpowiedziami nie dostają stopki.
- Rozmowa bez kodu w projekcie, np. wyjaśnienie błędu albo biblioteki, też jest wpisem, jeżeli odpowiedź
  wpłynęła na rozwiązanie.
- W projekcie zespołowym zespół prowadzi jeden dziennik, a przy każdym wpisie podaje autora.

Prowadzący sprawdza dziennik razem z historią repozytorium:

```bash
git log --oneline --grep="AI-Assisted"   # commity z kodem z AI
git log --stat --grep="AI-Assisted"      # te same commity z listą zmienionych plików
```

## Wpisy

Trzy wpisy poniżej to przykłady do usunięcia.

### 1. Podpowiedzi w edytorze (cały projekt)

- Narzędzie: GitHub Copilot w VS Code
- Okres: od 2026-11-03 do 2026-12-10
- Zakres: podpowiedzi pojedynczych linii i krótkich pętli w `src/`, około 15% linii
- Sprawdzenie: każda podpowiedź czytana przed przyjęciem
- Zapis rozmowy: brak, podpowiedzi w edytorze go nie zostawiają

### 2. Walidacja adresu e-mail (2026-11-12)

- Narzędzie: ChatGPT (GPT-5)
- Cel: wyrażenie regularne sprawdzające adres e-mail w formularzu rejestracji
- Co zrobiło AI: zaproponowało wyrażenie regularne i funkcję `validateEmail`
- Moja praca i sprawdzenie: 6 testów; wyrażenie odrzucało adresy z `+`, poprawione samodzielnie
- Zapis rozmowy: `https://chatgpt.com/share/…`
- Commity: stopka `AI-Assisted: ChatGPT, wpis 2`

### 3. Logowanie przez GitHub (2026-11-20)

- Narzędzie: Claude Code
- Cel: logowanie przez GitHub w backendzie i przycisk logowania w interfejsie
- Co zrobiło AI: plan zmian i kod w 11 plikach: trasy, obsługa sesji, komponent przycisku, testy
- Moja praca i sprawdzenie: przejrzany diff każdego pliku; poprawiona obsługa wygasłej sesji; testy
  przechodzą, logowanie sprawdzone ręcznie
- Zapis rozmowy: `ai-log/03-logowanie.md` (eksport poleceniem `/export`)
- Commity: 2 commity ze stopką `AI-Assisted: Claude Code, wpis 3`
