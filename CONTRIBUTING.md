# Contributing

1. Fork the repository and create a branch.
2. Set up what is listed in [REQUIREMENTS.md](REQUIREMENTS.md), then run `git config core.hooksPath .githooks`.
3. Before opening a pull request, run `mvn verify`.

## Conventions

- `contact/domain` must not depend on the web or database layers.
- Change the database only with a new file in `src/main/resources/db/migration`.
- Use made-up names and numbers in examples and tests.
- The pre-commit hook raises the version with every commit. Add a line for your change to [VERSIONS.md](VERSIONS.md).
- `scripts/badges.mjs` draws the README badges; no outside badge service is used.
