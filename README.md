# PulsePath - Circuit Rush

An original event-booth circuit-routing mini-game by Hariprasanth T. Rotate a 4 x 4 board to connect IN to OUT. Practice has no timer; Booth rush is 60 seconds. Hint, retry, keyboard movement, optional sound, reduced motion and local personal-best scores are included.

## Run the game

Serve `dist/` with any static web server, for example `python -m http.server 8045 --directory dist`, and open http://localhost:8045. No application backend, account, paid service or third-party game assets are required.

## Build and verify the fixtures

The original Java generator creates 40 deterministic, guaranteed-solvable circuits using randomized depth-first search. A browser breadth-first traversal follows reciprocal wire ends. Generated scrambles are verified not to start solved.

With JDK 21 or newer:

```
javac -d build src/LevelGenerator.java tests/LevelGeneratorTest.java
java -cp build LevelGeneratorTest
java -cp build LevelGenerator dist/levels.json
node --test tests/engine.test.mjs
```

IntelliJ IDEA 2025.3's real command-line formatter formatted the Java generator, its Java test, and both HTML pages on 10 December 2026. Its bundled JetBrains Runtime 21.0.8 compiled and ran the generator and test. See [the exact tooling workflow](docs/tooling.md). CSS and JavaScript were not supported by the available formatter plugins and are not claimed as IDE-formatted. The core game is original and uses no Riot, Cloud9 or third-party game artwork/data. GRID data is not used. Junie and Air were not used, and the optional AI workflow bonus is not claimed.

## Verified behavior

The Java suite passed for all 40 levels, including solvability, initially unsolved rotations, deterministic reproduction, degree-two wires, rotation identity and 33 distinct routes. All six browser-engine tests passed. Browser QA verified hints, arrow-key focus, forward/reverse keyboard rotation, a real completed circuit, score persistence after reload, 60-second timeout and untimed retry. No console errors or warnings were captured during this QA.

Live game: https://pulsepath-404.zestycarrot6.chatgpt.site

Source: https://github.com/ihariprasanth/pulsepath-circuit-rush

## Accessibility and privacy

Semantic buttons have connection and power-state labels. Keyboard arrow movement, Enter/Space rotation, reverse rotation, untimed practice, reduced motion by default and optional sound with text/visual equivalents are provided. No formal accessibility certification or user study is claimed. Top-five completed scores stay in browser localStorage and can be cleared. Scores are local convenience data, not a secure online competition.

## Scope and licensing

Static browser game plus original Java fixture-generation tooling. Forty circuits, no account system, network scoreboard, currency, paid upgrades or purchased game assets. MIT license. Deployment and submission status are recorded in the task report.

## Published demo

[Watch the public project demo](https://www.youtube.com/watch?v=nfhzvwJb5Pc). Published and verified on 11 December 2026. The in-app guide also includes this demo.
