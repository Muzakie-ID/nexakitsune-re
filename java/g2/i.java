package g2;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {
    @Override // g2.j
    public final void L(float f4, float f5, v vVar) {
        vVar.d(f5 * f4, 180.0f, 90.0f);
        float f6 = f5 * 2.0f * f4;
        r rVar = new r(0.0f, 0.0f, f6, f6);
        rVar.f2116f = 180.0f;
        rVar.f2117g = 90.0f;
        vVar.f2129g.add(rVar);
        p pVar = new p(rVar);
        vVar.a(180.0f);
        vVar.f2130h.add(pVar);
        vVar.f2127e = 270.0f;
        float f7 = (0.0f + f6) * 0.5f;
        float f8 = (f6 - 0.0f) / 2.0f;
        double d4 = 270.0f;
        vVar.f2125c = (((float) Math.cos(Math.toRadians(d4))) * f8) + f7;
        vVar.f2126d = (f8 * ((float) Math.sin(Math.toRadians(d4)))) + f7;
    }
}
