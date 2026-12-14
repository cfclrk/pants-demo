# After editing any dependencies here, regenerate the lockfile by running:
#
#     pants generate-lockfiles

# The Clojure language
jvm_artifact(
    name="clojure",
    group="org.clojure",
    artifact="clojure",
    version="1.12.8",
)

# For making HTTP requests
jvm_artifact(
    name="clj-http",
    group="clj-http",
    artifact="clj-http",
    version="3.13.1",
)

# cider-nrel: This is a development tool and nothing in clj_demo requires this.
# It is needed only on the classpath of the nREPL server that editors start (see
# .dir-locals.el), which names it on its command line:
#
#      pants repl ... clojure:nrepl clojure:cider-nrepl
#
# cider-nrel contains the CIDER nREPL middleware. Without it, CIDER only
# evaluates code: completion, jump-to-definition, the test runner and the
# debugger need it. Use the version your CIDER asks for
# (`cider-required-middleware-version`).
jvm_artifact(
    name="cider-nrepl",
    group="cider",
    artifact="cider-nrepl",
    version="0.65.1",
)

# The nREPL server. `pants repl --shell=nrepl` brings its own nREPL (version
# `[nrepl].version` in pants.toml), but cider-nrepl depends on nREPL too, and
# the lockfile's copy comes first on the classpath. So name the version here,
# rather than leave it to whatever cider-nrepl pulls in. Use the version
# cider-nrepl depends on, and keep `[nrepl].version` the same.
jvm_artifact(
    name="nrepl",
    group="nrepl",
    artifact="nrepl",
    version="1.7.0",
)
