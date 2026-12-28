# Room booking conflict checker

Administration and resource-scheduling exercise. Detect all overlapping booking pairs in each room, including nested reservations. Adjacent bookings are allowed because end times are exclusive. Input is an illustrative TSV with local date-times in a single implied time zone, not a multi-zone calendar. Room labels are normalized on import; IDs are unique and case-sensitive. The tool reports conflicts without modifying bookings.

Requires JDK 17+.

```sh
java BookingCheck.java bookings.tsv
javac BookingCheck.java BookingCheckTest.java
java BookingCheckTest
```

The sample should report one conflict (B1 and B2 in LAB A).
