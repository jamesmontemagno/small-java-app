# Small Java App

A minimal Maven-based Java application that opens cleanly in IntelliJ IDEA.

## Open in IntelliJ
1. Start IntelliJ IDEA.
2. Choose File > Open...
3. Select this project folder.
4. IntelliJ will detect the Maven project from `pom.xml`.

## Run
From the project root:

```bash
mvn test
mvn -DskipTests package
java -cp target/classes com.example.App
```

If you want to run from IntelliJ, open `src/main/java/com/example/App.java` and use the Run button.
