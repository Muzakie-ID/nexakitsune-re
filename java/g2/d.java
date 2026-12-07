package g2;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j {
    @Override // g2.j
    public final void L(float f4, float f5, v vVar) {
        vVar.d(f5 * f4, 180.0f, 90.0f);
        double d4 = f5;
        double d5 = f4;
        vVar.c((float) (Math.sin(Math.toRadians(90.0f)) * d4 * d5), (float) (Math.sin(Math.toRadians(0.0f)) * d4 * d5));
    }
}
