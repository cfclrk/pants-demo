python_sources()

python_tests(
    name="tests",
)

python_distribution(
    name="dist",
    dependencies=[":py_demo"],
    provides=python_artifact(
        name="py-demo",
        version="0.1.0",
        description="Minimal Python Project",
        long_description_content_type="text/markdown",
        # Pants otherwise derives this from `interpreter_constraints`, which
        # gives "==3.14.*".
        python_requires=">=3.14",
        project_urls={
            "Source": "https://github.com/cfclrk/pants-demo",
            "Tracker": "https://github.com/cfclrk/pants-demo/issues",
        },
    ),
    long_description_path="python/py_demo/README.md",
    entry_points={
        "console_scripts": {"py-demo": "py_demo.cli:cli"},
    },
)

# A PEX is a self-contained, executable zip of the program and its
# dependencies. `pants run` and `pants package` use this target.
pex_binary(
    name="py-demo",
    entry_point="py_demo.cli:cli",
)
