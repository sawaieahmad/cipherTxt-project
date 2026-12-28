# Four-Layer Password Encryption System
Requires Java 11+, no external libraries.

- Compile: `javac *.java`
- Run: `java Main`
- Tests and error cases: `java Main --test`

Order: Vigenere (CODE) -> Autokey (LOCK) -> Hill [[3,3],[2,5]] -> Caesar (7).
Case and spaces are preserved. With an odd number of letters, Hill leaves the last letter unchanged.

## Schedule and effort plan (edit to match your real plan)
| # | Task | Owner | Hours |
|---|------|-------|-------|
| 1 | Proposal and design documents | All | 3 each |
| 2 | Vigenere and Autokey | Ahmad | 4 |
| 3 | Hill cipher and matrix validation | Shahd | 4 |
| 4 | Caesar, main program, validation | Mahmoud | 4 |
| 5 | Handwritten calculations | All | 2 each |
| 6 | Testing and screenshots | All | 2 each |
| 7 | Final report and defense practice | All | 3 each |
