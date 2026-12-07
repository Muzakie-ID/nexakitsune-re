package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
public enum TextStyle {
    FULL(2, 0),
    FULL_STANDALONE(32770, 0),
    SHORT(1, 1),
    SHORT_STANDALONE(32769, 1),
    NARROW(4, 1),
    NARROW_STANDALONE(32772, 1);

    private final int calendarStyle;
    private final int zoneNameStyleIndex;

    TextStyle(int i4, int i5) {
        this.calendarStyle = i4;
        this.zoneNameStyleIndex = i5;
    }
}
