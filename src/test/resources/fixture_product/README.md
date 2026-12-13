# Fixture product

The tests use the jar in `libs/`.
After changing the Magik code, regenerate it from this directory, using Smallworld 5.3.6.1:

```sh
rm -rf libs
/opt/smallworld/core/bin/share/runalias -a config/gis_aliases build
```

Remove `libs/` first: modules which already have a jar are not compiled again.

The names of the compiled classes contain a number, which can change. Update these in `TestData.java`.

To run the tests of the fixture product itself, using MUnit:

```sh
/opt/smallworld/core/bin/share/runalias -a config/gis_aliases test
```
