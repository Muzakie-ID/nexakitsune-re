package d1;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f1242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f1243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f1244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f1245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f1246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1247f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f1248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f1249h;

    public b(AssetManager assetManager, l.a aVar, d dVar, String str, File file) {
        this.f1242a = aVar;
        this.f1243b = dVar;
        this.f1246e = str;
        this.f1245d = file;
        int i4 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i4 >= 24 && i4 <= 33) {
            switch (i4) {
                case 24:
                case 25:
                    bArr = e.f1266h;
                    break;
                case 26:
                    bArr = e.f1265g;
                    break;
                case 27:
                    bArr = e.f1264f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = e.f1263e;
                    break;
                case 31:
                case 32:
                case 33:
                    bArr = e.f1262d;
                    break;
            }
        }
        this.f1244c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f1243b.j();
            }
            return null;
        }
    }

    public final void b(int i4, Serializable serializable) {
        this.f1242a.execute(new a(i4, 0, this, serializable));
    }
}
