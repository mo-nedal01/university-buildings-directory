# University buildings directory

Store campus buildings in a binary search tree keyed by ID. Add, find or delete buildings and inspect tree height, node count and traversals.

## Run locally

Use JDK 25 and PowerShell from the repository root.

```powershell
javac -encoding UTF-8 -d out src/Assignmnet_03/*.java
java -cp out Assignmnet_03.Main
```

## Try it

Insert IDs 20, 10 and 30. In-order traversal should return 10, 20 and 30. Delete 20 and confirm that both remaining buildings are searchable.
