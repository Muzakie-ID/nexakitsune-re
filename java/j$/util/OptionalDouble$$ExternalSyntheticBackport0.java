package j$.util;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class OptionalDouble$$ExternalSyntheticBackport0 {
    public static /* synthetic */ int m(double d4) {
        long jDoubleToLongBits = Double.doubleToLongBits(d4);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
