# Purchase receipt matching

ERP learning project: compare a single purchase order's unique SKU quantities against multiple goods receipts, flagging shortages, excess and unordered items. Quantities are positive whole units; IDs are case-insensitive. The TSV files are synthetic. No prices, stock movements or real ERP integration.

Requires JDK 17+.

```sh
java ReceiptMatch.java orders.tsv receipts.tsv
javac ReceiptMatch.java ReceiptMatchTest.java
java ReceiptMatchTest
```

Example: KB-01 is matched, MON-01 short, USB-01 excess and NET-01 unordered.
