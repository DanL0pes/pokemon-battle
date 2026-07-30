# Contributing

## Branching

Branch off from `develop`. Never commit directly to `main` or `develop`.

| Pattern         | When to use                              |
|-----------------|------------------------------------------|
| `feat/<name>`   | New feature or endpoint                  |
| `fix/<name>`    | Bug fix                                  |
| `chore/<name>`  | Config, dependencies, tooling, CI        |
| `docs/<name>`   | Documentation only                       |
| `refactor/<name>` | Code restructuring, no behavior change |

Examples: `feat/team-management`, `fix/jwt-expiration`, `chore/update-dependencies`

## Commits

Follow [Conventional Commits](https://www.conventionalcommits.org/):

```
<type>: <short description>
```

| Type       | When to use                              |
|------------|------------------------------------------|
| `feat`     | New feature                              |
| `fix`      | Bug fix                                  |
| `chore`    | Config, dependencies, tooling            |
| `docs`     | Documentation only                       |
| `refactor` | Code restructuring, no behavior change   |
| `test`     | Adding or fixing tests                   |

Rules:
- Use the **imperative mood**: `feat: add team management endpoints` not `feat: added...`
- Keep it **under 72 characters**
- No period at the end

## Pull Requests

- Always target `develop`, never `main`
- One feature or fix per PR — keep scope small
- PR title follows the same convention as commits: `feat: add team management endpoints`
- Make sure the project builds and tests pass before opening a PR

## Workflow

```
main        ← production-ready, merged from develop via PR
develop     ← integration branch
feat/<name> ← your work branch, merged into develop via PR
```
