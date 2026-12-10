# JetBrains development-tool workflow

Executed on 10 December 2026 using the official IntelliJ IDEA 2025.3 Windows distribution, build IU-253.28294.334. The downloaded archive was checked against JetBrains' official SHA-256 before execution.

The IDE's command-line formatter processed `src/LevelGenerator.java`, `tests/LevelGeneratorTest.java`, `dist/index.html` and `dist/guide.html` successfully. It expanded the Java source into readable statements and blocks, and consistently formatted the HTML. The existing formatter plugins did not support the CSS or JavaScript modules; those files were skipped. No IDE editing session, Junie interaction or Air orchestration is claimed.

Reproduce with an IntelliJ IDEA installation:

```text
bin/format.bat -allowDefaults src/LevelGenerator.java tests/LevelGeneratorTest.java dist/index.html dist/guide.html
jbr/bin/javac.exe -d build src/LevelGenerator.java tests/LevelGeneratorTest.java
jbr/bin/java.exe -cp build LevelGeneratorTest
jbr/bin/java.exe -cp build LevelGenerator dist/levels.json
node --test tests/engine.test.mjs
```

Actual formatter summary:

```text
IntelliJ IDEA 2025.3, build IU-253.28294.334 Formatter
LevelGenerator.java ... OK
LevelGeneratorTest.java ... OK
index.html ... OK
guide.html ... OK
styles.css ... Skipped, not supported.
engine.mjs ... Skipped, not supported.
game.mjs ... Skipped, not supported.
7 file(s) scanned.
4 file(s) formatted.
```

Actual Java suite result:

```text
PASS: 40 levels, guaranteed paths, initial scramble, reproducibility,
wire degree and rotation identity. Distinct routes: 33
Wrote 40 solvable, initially unsolved circuits to dist/levels.json
```

All six Node browser-engine tests passed. Java-generated fixtures exactly matched the browser-tested preview fixtures. A separate headless IDE inspection attempt stopped because the project SDK was not recognized; it is not reported as a passing inspection. Compilation, generator validation, engine tests and browser QA are the completed checks.

The project metadata in `.idea/` describes the original Java module. Configure your own JDK 21 when opening it interactively. No credentials or user-specific IDE workspace file is committed. No paid subscription was activated.

Documentation: [JetBrains command-line formatter](https://www.jetbrains.com/help/idea/command-line-formatter.html).
