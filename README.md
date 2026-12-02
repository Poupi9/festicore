# FestiCore: festival ticketing system in Java

A command-line application to manage a music festival: concert program, ticket and pass sales, capacity limits and dynamic pricing.

School project (3rd year, ESIEA) by Théo Larouco and Geoffrey Prevot.

## Features

- **Dynamic pricing** with a chain of rules, easy to extend
- **Quota management** per offer, with dedicated exceptions
- **User accounts**, reservations and activity history
- **Search** in the program by date
- **JSON persistence** of the application state with Jackson
- **Multi-currency price formatting** in the code base (the CLI displays euros)
- **Tests** with JUnit 5

## Getting started

Requirement: JDK 23. The Jackson libraries are in `lib/`.

```bash
javac -d out -cp "lib/*" $(find src -name '*.java')
```

```bash
java -cp "out:lib/*" festicore.MainTest
```

On Windows, use `;` instead of `:` in the classpath. The state is saved in `festicore_data.json`.

## Commands

| Command | Action |
|---|---|
| `--i` | Create an account |
| `--c` | Log in |
| `--p` | Show the program |
| `--r` | Search concerts by date |
| `--b` | Buy a ticket |
| `--a` | Show my reservations |
| `--h` | Help |
| `exit` | Save and quit |

## Pricing rules

`PricingService` applies the rules in this order, each one on the price returned by the previous one (strategy pattern through the `PricingRule` interface).

| Rule | Condition | Effect |
|---|---|---|
| Time | 20, 15, 10, 5 and 0 days before the event | +10% at each step reached, compounded |
| Stock | at least 50% / 75% / 90% sold | +10% / +25% / +50% |
| Loyalty | more than 5 / 10 / 15 / 20 history events | +5% / +10% / +15% / +20% |
| VIP | VIP or Backstage pass | +15% |

## Architecture

| Package (`src/festicore/`) | Role |
|---|---|
| `core_create` | Festival, concerts, artists, stages |
| `offers` | Passes, tickets, activities |
| `business_logic` | Pricing rules and capacity |
| `sales` | Reservations, cancellations, refunds |
| `users_history` | Users, credentials, history |
| `utility_locale` | Money and formatting |
| `infrastructure` | JSON storage, logging, exceptions |
| `ui` | Command-line interface |

UML diagram: [`DiagramFin.puml`](DiagramFin.puml).

## Tests

The tests are in `test/` and run automatically with GitHub Actions (`.github/workflows/ci.yml`).

To run them locally, download the [JUnit console launcher](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/) as `junit.jar`, build the application as above, then:

```bash
javac -d out-test -cp "out:lib/*:junit.jar" $(find test -name '*.java')
```

```bash
java -jar junit.jar execute --class-path "out:out-test:lib/*" --scan-class-path out-test
```

## My contribution (Geoffrey)

I worked mostly on the command-line interface, user accounts and reservations.
