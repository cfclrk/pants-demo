# Pants Demo

A sample Pants monorepo with Python and Clojure. For Clojure, this uses [my fork][] of the experimental Clojure backend.

[my fork]: https://github.com/cfclrk/pants_backend_clojure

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
pants export --resolve=python-default
```

That creates a virtual environment in `dist/export/python/virtualenvs/python-default`. Many editors won't automatically find that, so some options are:

- Create a symlink to the venv at `python/.venv`
- Emacs: if you use [pet](https://github.com/wyuenho/emacs-pet), the [`.dir-locals.el`](.dir-locals.el) sets the path. There is an open issue <https://github.com/wyuenho/emacs-pet/issues/99> in pet to automatically handle Pants repos.

Most tooling doesn't know how to find the virtual environment that Pants creates, which is the only reason for the symlink. Re-run the script after changing dependencies or upgrading Python.

### Dependencies

Python dependencies are defined in `python/pyproject.toml`. After adding or changing a dependency, run:

```shell
pants generate-lockfiles               # Lock deps in python/default.lock
pants export --resolve=python-default  # Regenerate the venv
```

## Clojure

Pants downloads the JDK specified in the `pants.toml`, so there is no need for a separate JDK installation. Clojure itself is specified as a `jvm_artifact` dependency in [`clojure/BUILD`](./clojure/BUILD).

Pants support for Clojure support comes from [pants-backend-clojure][], an experimental Pants plugin.

All Clojure code and config is in the `clojure` directory.

[pants-backend-clojure]: https://github.com/enragedginger/pants_backend_clojure

### Run the sample CLI program

The Clojure backend does not implement `pants run` yet, so there's a little extra work here:

```shell
pants package clojure/clj_demo:clj-demo

JAVA=$(find ~/.cache/pants/named_caches/coursier/arc \
            -path '*temurin25*' \
            -path '*/bin/java' \
            -type f | sort | tail -1)

"$JAVA" -jar dist/clojure.clj_demo/clj-demo.jar --foo bar
```

### Starting a REPL

Start a standard Clojure CLI repl:

```shell
pants repl --shell=clojure clojure::
```

Start a Rebel Readline REPL, which has highlighting and completion:

```shell
pants repl --shell=rebel clojure::
```

Start an nREPL server:

```shell
pants repl --shell=nrepl clojure::
```

Start an nREPL server with middleware from cider-nrepl:

```shell
pants repl --shell=nrepl clojure:: \
      --nrepl-extra-artifacts=cider:cider-nrepl:0.65.1 \
      --nrepl-middleware=cider.nrepl/cider-middleware
```

In Emacs, start a CIDER repl by running `M-x cider-jack-in-clj`. The [`.dir-local.el`](.dir-locals.el) customizes the jack-in command to properly start a CIDER repl.

### Development Experience

Set your Clojure LSP server's project root to the `clojure` directory (not the git repo root). `clojure-lsp` currently gets its classpath via [a script](clojure/clojure-classpath), because the clojure backend hasn't yet implemented a way to export the classpath. The script requires `python3` on you PATH.

`pants lint` and `pants fmt` only read clj-kondo and cljfmt config at the repository root, while clojure-lsp reads it from `clojure/`. [`clojure/.clj-kondo/config.edn`](clojure/.clj-kondo/config.edn) is for clojure-lsp only: it stops clojure-lsp from linting the hook code that clj-kondo copies into that directory.

### Dependencies

Dependencies are `jvm_artifact` targets in [`clojure/BUILD`](clojure/BUILD). After adding or changing a dependency, regenerate the lockfile by running:

```shell
pants generate-lockfiles
```
