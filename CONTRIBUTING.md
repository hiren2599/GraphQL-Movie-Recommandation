# Contributing to Movie Suggestion App

We love your input! We want to make contributing to this project as easy and transparent as possible.

## Development Process

We use GitHub to host code, to track issues and feature requests, as well as accept pull requests.

### Pull Request Process

1. Fork the repo and create your branch from `main`
2. If you've added code that should be tested, add tests
3. Ensure your code follows the project's style guidelines
4. Write clear commit messages
5. Submit a pull request

### Coding Standards

**Backend (Java):**
- Follow Google Java Style Guide
- Use meaningful variable and method names
- Add JavaDoc comments for public methods
- Keep methods small and focused

**Frontend (JavaScript):**
- Use ES6+ syntax
- Follow Airbnb JavaScript Style Guide
- Use functional components with hooks
- Add PropTypes for component validation

### Git Workflow

```bash
# 1. Fork and clone
git clone https://github.com/yourusername/movie-suggestion-app.git
cd movie-suggestion-app

# 2. Create feature branch
git checkout -b feature/your-feature-name

# 3. Make changes and commit
git add .
git commit -m "feat: add your feature description"

# 4. Push to your fork
git push origin feature/your-feature-name

# 5. Create Pull Request on GitHub
```

### Commit Message Format

- `feat:` A new feature
- `fix:` A bug fix
- `docs:` Documentation only changes
- `style:` Changes that don't affect code meaning
- `refactor:` Code change that neither fixes a bug nor adds feature
- `perf:` Code change that improves performance
- `test:` Adding missing tests or correcting existing tests

**Example:**
```
feat: add movie filtering by release year
fix: resolve CORS error on preferences endpoint
docs: update README with deployment instructions
```

## Reporting Issues

### Bug Reports
Please include:
- Clear, descriptive title
- Step-by-step reproduction
- Expected behavior
- Actual behavior
- Screenshots/logs if applicable
- Environment (OS, Java version, Node version)

### Feature Requests
Please include:
- Clear use case
- Why this feature is needed
- Suggested implementation (if any)

## Getting Help

- Read the [README.md](README.md) thoroughly
- Check existing [Issues](https://github.com/yourusername/movie-suggestion-app/issues)
- Start a [Discussion](https://github.com/yourusername/movie-suggestion-app/discussions)

## License

By contributing, you agree that your contributions will be licensed under its MIT License.

Thank you for contributing! 🎉
