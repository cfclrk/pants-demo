# Pants Demo

A sample Pants monorepo with Python and Clojure.

## Working in the monorepo

Top-level commands that work across all languages:

   | Task                                              | Command            |
   |---------------------------------------------------|--------------------|
   | Run tests                                         | `pants test ::`    |
   | Type check (mypy for Python, compile for Clojure) | `pants check ::`   |
   | Build the wheel, sdist, PEX, and uberjar          | `pants package ::` |

## Python

Pants installs the Python version defined in the `pants.toml`, so there is no need for a separate Python installation.

All Python code and config is in the `python` directory.

### Run the sample CLI program

```shell
pants run python/py_demo:py-demo -- --foo bar
```

### Starting a REPL

Start a standard Python REPL:

```shell
pants repl python::
```

Start an IPython REPL:

```shell
pants repl --repl-shell=ipython python::
```

### Development Experience

Set your Python LSP server's project root to the `python` directory (not the git repo root).

To generate a local Python virtual environment:

```shell
python/export-venv
```

This script:

- Runs `pants export --resolve=python-default` to create a virtual environment in the `dist/` directory.
- Creates a symlink to the venv `python/.venv`

Most tooling doesn't know how to find the virtual environment that Pants creates in the `dist/` directory, which is why the symlink is necessary. Re-run the script after changing dependencies or upgrading Python.

### Dependencies

Python dependencies are defined in `python/pyproject.toml`. After adding or changing a dependency, run:

```shell
pants generate-lockfiles  # Lock the new deps in python/default.lock
python/export-venv        # Update your local venv
```

## Clojure

Pants downloads the JDK specified in the `pants.toml`, so there is no need for a separate JDK installation. Clojure is specified as a `jvm_artifact` dependency in [`clojure/BUILD`](./clojure/BUILD).

Pants support for Clojure support comes from [pants-backend-clojure][], a third-party Pants plugin.

All Clojure code and config is in the `clojure` directory.

[pants-backend-clojure]: https://github.com/enragedginger/pants_backend_clojure

### Run the sample CLI program

The Clojure backend has no `pants run` yet, so there's a little extra work here:

```shell
pants package clojure/clj_demo:clj-demo
JAVA=$(find ~/.cache/pants/named_caches/coursier/arc -path '*temurin21*' -path '*/bin/java' -type f | sort | tail -1)
"$JAVA" -jar dist/clojure.clj_demo/clj-demo.jar --foo bar
```

### Starting a REPL

Start a standard Clojure CLI repl:

```shell
pants repl --shell=clojure 'clojure/**/*.clj'
```

Start a Rebel Readline REPL, which has highlighting and completion:

```shell
pants repl --shell=rebel 'clojure/**/*.clj'
```

Start an nREPL server:

```shell
pants --no-pantsd repl --shell=nrepl 'clojure/**/*.clj'
```

Start an nREPL server with middleware from cider-nrepl:

```shell
pants --no-pantsd repl --shell=nrepl 'clojure/**/*.clj' \
      --nrepl-extra-artifacts=cider:cider-nrepl:0.65.1 \
      --nrepl-middleware=cider.nrepl/cider-middleware
```

Or alternatively, if everyone using the project wants the cider-nrepl middleware, the two nrepl options could be added to the `pants.toml`:

```toml
[nrepl]
extra_artifacts = ["cider:cider-nrepl:0.65.1"]
middleware = ["cider.nrepl/cider-middleware"]
```

In Emacs, start a CIDER repl by running `M-x cider-jack-in-clj`. The [`.dir-local.el`](.dir-locals.el) customizes the command to run to start the CIDER repl.

### Development Experience

Set your Clojure LSP server's project root to the `clojure` directory (not the git repo root).

clojure-lsp gets its classpath by running a script [`clojure/clojure-classpath`](clojure/clojure-classpath). The script needs `python3` on your `PATH`.

`pants lint` and `pants fmt` only read clj-kondo and cljfmt config at the repository root, while clojure-lsp reads it from `clojure/`. [`clojure/.clj-kondo/config.edn`](clojure/.clj-kondo/config.edn) is for clojure-lsp only: it stops clojure-lsp from linting the hook code that clj-kondo copies into that directory.

### Dependencies

Dependencies are `jvm_artifact` targets in [`clojure/BUILD`](clojure/BUILD). After adding or changing a dependency, regenerate the lockfile by running:

```shell
pants generate-lockfiles
```
