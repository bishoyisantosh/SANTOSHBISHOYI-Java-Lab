# IT asset lifecycle tracker

Learn state-machine validation for IT asset support. Replay a synthetic event log in order, validating registration, allocation, return, repair and retirement. A rejected event preserves the earlier state; retired assets cannot be assigned again. Devices must return before repair or retirement. The demo has no database, real inventory, timestamps or authentication.

Requires JDK 17+.

```sh
java AssetLifecycle.java events.tsv
javac AssetLifecycle.java AssetLifecycleTest.java
java AssetLifecycleTest
```

The demo rejects two operations on AST-0001 while allowing AST-0002 to be independently assigned.
