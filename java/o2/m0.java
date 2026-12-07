package o2;

import com.nexa_kitsune.EditorEfekPopup;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3769a;

    public /* synthetic */ m0(int i4) {
        this.f3769a = i4;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f3769a) {
            case 0:
                int i4 = EditorEfekPopup.P0;
                g2.j.n(file);
                String name = file.getName();
                g2.j.p(name, "getName(...)");
                return g2.j.d(j3.m.X0(name, '.', ""), "json");
            case 1:
                p2.m mVar = p2.q0.f4124a;
                return file.isDirectory();
            default:
                return file.isDirectory() && !g2.j.d(file.getName(), "nexa_photos");
        }
    }
}
