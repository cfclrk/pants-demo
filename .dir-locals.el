;; Emacs settings for this repository. See the Clojure section of README.md.

((clojure-mode
  . (;; The project root is where pants.toml is
     (clojure-build-tool-files . ("pants.toml"))

     ;; The command `cider-jack-in-clj' runs: an nREPL server with the classpath
     ;; and JDK that Pants uses.
     ;;
     ;; `--no-pantsd' keeps this long-running process off the pantsd daemon, so
     ;; other pants commands can run while the REPL is up.
     (cider-jack-in-cmd
      . "pants --no-pantsd repl --shell=nrepl clojure:: \
           --nrepl-extra-artifacts=cider:cider-nrepl:0.65.1 \
           --nrepl-middleware=cider.nrepl/cider-middleware")))

 (python-base-mode
  . (;; Tells pet where the python virtual environment is
     (pet-venv-dir-names . ("dist/export/python/virtualenvs/python-default/3.14.4/")))))
