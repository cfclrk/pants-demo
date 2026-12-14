clojure_sources(
    dependencies=[":resources"],
)

clojure_tests(
    name="tests",
    dependencies=[":resources"],
)

# Files on the classpath, next to the code that reads them. Pants doesn't infer
# a dependency from an `io/resource` call, so the targets above list this.
resources(
    name="resources",
    sources=["*.txt"],
)

# An executable uberjar: `pants package` writes it to dist/, and it runs with
# `java -jar`.
clojure_deploy_jar(
    name="clj-demo",
    main="clj-demo.main",
    # Pants doesn't infer this from `main`, so depend on the project's sources.
    # Their own dependencies (clj-http, resources, ...) follow from there.
    dependencies=[":clj_demo"],
)
