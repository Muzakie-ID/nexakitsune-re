package b3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f659f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, File file) {
        super(file);
        g2.j.q(file, "rootDir");
        this.f659f = gVar;
    }

    @Override // b3.h
    public final File a() {
        boolean z3 = this.f658e;
        File file = this.f669a;
        g gVar = this.f659f;
        if (!z3 && this.f656c == null) {
            gVar.f668f.getClass();
            File[] fileArrListFiles = file.listFiles();
            this.f656c = fileArrListFiles;
            if (fileArrListFiles == null) {
                gVar.f668f.getClass();
                this.f658e = true;
            }
        }
        File[] fileArr = this.f656c;
        if (fileArr != null) {
            int i4 = this.f657d;
            g2.j.n(fileArr);
            if (i4 < fileArr.length) {
                File[] fileArr2 = this.f656c;
                g2.j.n(fileArr2);
                int i5 = this.f657d;
                this.f657d = i5 + 1;
                return fileArr2[i5];
            }
        }
        if (this.f655b) {
            gVar.f668f.getClass();
            return null;
        }
        this.f655b = true;
        return file;
    }
}
