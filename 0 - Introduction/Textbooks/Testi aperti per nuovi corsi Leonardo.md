# Testi aperti per nuovi corsi Leonardo

Oct 21, 2026 · @MiM

Nei repository considerati ci sono parecchi testi adatti a corsi "companion" con Leonardo, e alcuni sono più vicini all'impostazione di Leonardo dei testi usati oggi. Sono divisi in tre gruppi: estensioni dei percorsi esistenti, nuove aree di matematica, scienze applicate.

## Correzione sulle licenze OpenStax

L'introduzione ai corsi dice che i libri OpenStax citati sono tutti CC BY-NC-SA 4.0: non è così per tutti, quindi conviene indicare la licenza corso per corso.

- [Introductory Statistics 2e](https://openstax.org/books/introductory-statistics-2e/pages/preface) e [Introductory Business Statistics 2e](https://openstax.org/books/introductory-business-statistics-2e/pages/preface) sono CC BY 4.0.
- *Calculus* resta CC BY-NC-SA 4.0.
- Le licenze cambiano anche tra edizioni: la [prefazione attuale di University Physics](https://openstax.org/books/university-physics-volume-1/pages/preface) indica CC BY-NC-SA 4.0, una [versione precedente](https://charma.uprm.edu/~mendez/Lectures/OpenStax_v1/v1_ed0_openstax_preface.pdf) indicava CC BY. Va controllata l'edizione esatta che si segue.

## Estensioni dei percorsi esistenti

Cinque testi allargano i percorsi già previsti: Lebl per DE, Langtangen dopo NM, Orloff tra CA e ST, Axler dopo LA, Grinstead e Snell dopo FP.

### DE – Lebl, *Notes on Diffy Qs*

Testo dell'Open Textbook Library, approvato AIM. Copre equazioni del primo ordine, lineari di ordine superiore, sistemi, serie di Fourier e PDE, problemi agli autovalori, trasformata di Laplace e metodi per serie di potenze. L'autore lo presenta come testo autonomo o come compagno di un altro manuale, con le corrispondenze di sezione già indicate.

Licenza doppia, CC BY-NC-SA 4.0 e CC BY-SA 4.0: si sceglie quella compatibile con l'uso. Può affiancare o sostituire OpenStax in DE, e aprire la strada a un modulo sulle PDE, oggi fuori programma. [Open Textbook Library](https://open.umn.edu/opentextbooks/formats/106) · [PDF v6.8](https://www.jirka.org/diffyqs/diffyqs.pdf)

### Dopo NM e DE – Langtangen e Linge, *Finite Difference Computing with PDEs*

Springer, in DOAB, licenza CC BY 4.0. Tratta la costruzione di schemi alle differenze finite, l'implementazione e la verifica del codice, l'analisi del comportamento fisico delle soluzioni numeriche. I capitoli vanno dalle ODE di vibrazione alle equazioni d'onda, diffusione, avvezione, problemi non lineari e analisi dell'errore di troncamento.

È il seguito naturale di NM. Nella stessa collana ci sono altri titoli open access, come *Programming for Computations* e *Finite Difference Computing with Exponential Decay Models*: le loro licenze non sono verificate. [Springer](https://link.springer.com/10.1007/978-3-319-55456-3)

### Ponte tra CA e ST – Orloff, *Complex Variables with Applications*

Su LibreTexts, dal MIT OpenCourseWare, licenza CC BY-NC-SA 4.0, la stessa dei corsi Leonardo. Tra le applicazioni: funzioni armoniche, flussi bidimensionali, integrali calcolati con i residui, trasformate di Laplace e di Fourier. Un corso di variabile complessa preparerebbe bene ST e CT. [LibreTexts](<https://math.libretexts.org/Bookshelves/Analysis/Complex_Variables_with_Applications_(Orloff)>)

### Seguito di LA – Axler, *Linear Algebra Done Right*, 4ª ed.

Ora open access sotto CC BY-NC 4.0. Pensato per un secondo corso di algebra lineare, triennio avanzato e inizio magistrale, con ampio spazio a SVD e algebra multilineare. È rigoroso e con poche applicazioni: adatto a un corso avanzato, meno a uno computazionale. [Sito dell'autore](https://linear.axler.net/) · [AIM](https://textbooks.aimath.org/textbooks/approved-textbooks/axler/)

### Seguito di FP – Grinstead e Snell, *Introduction to Probability*

Approvato AIM, anche su LibreTexts, licenza GNU Free Documentation License. Oltre alla probabilità di base, i capitoli finali trattano funzioni generatrici, catene di Markov e passeggiate aleatorie: materiale per un corso sui processi stocastici. Il libro usa già simulazioni al computer a scopo didattico. [AIM](https://textbooks.aimath.org/textbooks/approved-textbooks/grinstead-snell/)

## Nuove aree di matematica

Tre testi aprirebbero aree nuove: algebra astratta e matematica discreta sono adattabili, la teoria dei numeri solo come lettura.

### Algebra astratta – Judson, *Abstract Algebra: Theory and Applications*

Approvato AIM, licenza GFDL. Ogni capitolo ha esercizi in Sage, e le applicazioni includono teoria dei codici e crittografia. L'aritmetica esatta di Leonardo qui è di casa. [PDF](https://judsonbooks.org/aata-files/aata-20240706.pdf)

### Teoria dei numeri – Stein, *Elementary Number Theory: Primes, Congruences, and Secrets*

Approvato AIM. Usa Sage per esempi realistici, come codici RSA con primi di oltre 30 cifre. Il copyright resta a Springer: il PDF è gratuito da scaricare e stampare, ma non adattabile. Va bene solo come lettura di riferimento. [AIM](https://textbooks.aimath.org/textbooks/approved-textbooks/stein/)

### Matematica discreta – Levin, *Discrete Mathematics: An Open Introduction*

Licenza CC BY-SA. Potrebbe affiancare BL nel percorso Reasoning. [BCcampus, OER by Discipline](https://opentextbc.ca/oerdiscipline/chapter/math/)

## Scienze applicate

Il testo più affine al progetto Leonardo è *Structure and Interpretation of Classical Mechanics*; chimica e biologia hanno due buoni testi di metodi matematici.

### Meccanica – Sussman e Wisdom, *Structure and Interpretation of Classical Mechanics*

MIT Press, open access in [OAPEN](https://library.oapen.org/handle/20.500.12657/26048). Usa il calcolo per vincolare la notazione, formalizzare i metodi, simulare e fare analisi simbolica. Il computer deve interpretare ogni espressione, e questo dà allo studente un riscontro immediato sulla sua correttezza.

I capitoli coprono meccanica lagrangiana e hamiltoniana e struttura dello spazio delle fasi. Il codice originale è in Scheme, quindi un companion in Leonardo sarebbe di fatto una traduzione. La licenza va verificata: una [fonte secondaria](https://feedbagel.com/post/structure-and-interpretation-of-classical-mechanics-second-edition-textbook) sulla versione HTML non ufficiale la riporta in modo contraddittorio, come CC BY-NC-SA 3.0 e insieme CC BY-SA 3.0.

### Chimica – Levitus, *Mathematical Methods in Chemistry*

Su LibreTexts. Introduce metodi matematici e computazionali per cinetica chimica, termodinamica e chimica quantistica, con capitoli su numeri complessi, serie ed equazioni differenziali del primo e secondo ordine. La copia consultata riporta la licenza LibreTexts predefinita CC BY-NC-SA 3.0, da controllare sulla pagina del libro.

Per gli esempi applicati c'è anche OpenStax [Chemistry 2e](https://openstax.org/books/chemistry-2e/pages/preface), sotto CC BY 4.0.

### Biologia – Chasnov, *Mathematical Biology*

HKUST, licenza Creative Commons Attribution 3.0 Hong Kong. Copre dinamica di popolazione, crescita stocastica e genetica di popolazione. Il libro non ha esercizi, che un companion potrebbe fornire. Si presta a un corso applicato che riusi DE e FP. [PDF](https://www.math.hkust.edu.hk/~machas/mathematical-biology.pdf)

## Dove non ho trovato candidati forti

- **Matematica C3**: è di livello liceale.
- **Pressbooks e BCcampus**: per queste materie ospitano soprattutto copie di libri OpenStax.
- **NCBI Bookshelf e Open Book Publishers**: non esplorati a fondo per queste materie.

## Licenze e compatibilità

I testi CC BY si combinano senza problemi con i corsi Leonardo in CC BY-NC-SA; i testi in GFDL no. La GFDL richiede che le opere derivate restino in GFDL, che non è compatibile con CC BY-NC-SA. Per quei corsi, o il libro resta lettura parallela senza adattarne il testo, o le lezioni derivate escono in GFDL.

| Testo | Area | Licenza | Adattabile nei corsi BY-NC-SA |
| --- | --- | --- | --- |
| Lebl, *Notes on Diffy Qs* | DE, PDE | CC BY-NC-SA 4.0 / CC BY-SA 4.0 | Sì |
| Langtangen e Linge, *Finite Difference Computing with PDEs* | Dopo NM e DE | CC BY 4.0 | Sì |
| Orloff, *Complex Variables with Applications* | Tra CA e ST | CC BY-NC-SA 4.0 | Sì |
| Axler, *Linear Algebra Done Right* 4ª ed. | Dopo LA | CC BY-NC 4.0 | Sì |
| Grinstead e Snell, *Introduction to Probability* | Dopo FP | GFDL | Solo in GFDL |
| Judson, *Abstract Algebra* | Algebra astratta | GFDL | Solo in GFDL |
| Stein, *Elementary Number Theory* | Teoria dei numeri | Copyright Springer | No, solo lettura |
| Levin, *Discrete Mathematics* | Accanto a BL | CC BY-SA | Da verificare: la SA chiede la stessa licenza |
| Sussman e Wisdom, *SICM* | Meccanica | Da verificare | Da verificare |
| Levitus, *Mathematical Methods in Chemistry* | Chimica | CC BY-NC-SA 3.0 (da verificare) | Sì |
| OpenStax, *Chemistry 2e* | Chimica | CC BY 4.0 | Sì |
| Chasnov, *Mathematical Biology* | Biologia | CC BY 3.0 HK | Sì |

## Fonti

- [Introductory Statistics 2e – prefazione OpenStax](https://openstax.org/books/introductory-statistics-2e/pages/preface)
- [Introductory Business Statistics 2e – prefazione OpenStax](https://openstax.org/books/introductory-business-statistics-2e/pages/preface)
- [University Physics – prefazione OpenStax](https://openstax.org/books/university-physics-volume-1/pages/preface)
- [University Physics – prefazione precedente (PDF)](https://charma.uprm.edu/~mendez/Lectures/OpenStax_v1/v1_ed0_openstax_preface.pdf)
- [Chemistry 2e – prefazione OpenStax](https://openstax.org/books/chemistry-2e/pages/preface)
- [Notes on Diffy Qs – Open Textbook Library](https://open.umn.edu/opentextbooks/formats/106)
- [Notes on Diffy Qs – PDF v6.8](https://www.jirka.org/diffyqs/diffyqs.pdf)
- [Finite Difference Computing with PDEs – Springer](https://link.springer.com/10.1007/978-3-319-55456-3)
- [Finite Difference Computing with PDEs – indice](https://oalib-perpustakaan.upi.edu/Record/978-3-319-55456-3/TOC?print=1)
- [Titoli collegati della collana](https://oalib-perpustakaan.upi.edu/Record/978-3-319-55456-3/Similar)
- [Complex Variables with Applications (Orloff) – LibreTexts](<https://math.libretexts.org/Bookshelves/Analysis/Complex_Variables_with_Applications_(Orloff)>)
- [Linear Algebra Done Right – sito dell'autore](https://linear.axler.net/)
- [Linear Algebra Done Right – AIM](https://textbooks.aimath.org/textbooks/approved-textbooks/axler/)
- [Introduction to Probability (Grinstead e Snell) – AIM](https://textbooks.aimath.org/textbooks/approved-textbooks/grinstead-snell/)
- [Abstract Algebra: Theory and Applications – PDF](https://judsonbooks.org/aata-files/aata-20240706.pdf)
- [Elementary Number Theory (Stein) – AIM](https://textbooks.aimath.org/textbooks/approved-textbooks/stein/)
- [BCcampus OER by Discipline – Math](https://opentextbc.ca/oerdiscipline/chapter/math/)
- [Structure and Interpretation of Classical Mechanics – OAPEN](https://library.oapen.org/handle/20.500.12657/26048)
- [SICM – nota sulla licenza dell'HTML non ufficiale](https://feedbagel.com/post/structure-and-interpretation-of-classical-mechanics-second-edition-textbook)
- [Mathematical Methods in Chemistry (Levitus) – copia PDF](https://www.scribd.com/document/481737577/Mathematical-Methods-in-Chemistry-pdf)
- [Mathematical Biology (Chasnov) – PDF](https://www.math.hkust.edu.hk/~machas/mathematical-biology.pdf)
- [Chasnov – QUBES Hub](https://qubeshub.org/publications/3760/)
