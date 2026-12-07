package z0;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends Writer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final StringBuilder f5072d = new StringBuilder(128);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5071c = "FragmentManager";

    public final void a() {
        StringBuilder sb = this.f5072d;
        if (sb.length() > 0) {
            Log.d(this.f5071c, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            char c4 = cArr[i4 + i6];
            if (c4 == '\n') {
                a();
            } else {
                this.f5072d.append(c4);
            }
        }
    }
}
