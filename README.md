# Labcorp QA Automation Assessment

## Run All Tests

```bash
mvn clean test
```

## Run UI Only

```bash
mvn clean test -Dcucumber.filter.tags="@ui"
```

Headless Chrome:

```bash
mvn clean test -Dcucumber.filter.tags="@ui" -Dheadless=true
```

## Run API Only

```bash
mvn clean test -Dcucumber.filter.tags="@api"
```

## Reports

After execution:

- HTML report: `target/cucumber-report.html`
- JSON report: `target/cucumber-report.json`