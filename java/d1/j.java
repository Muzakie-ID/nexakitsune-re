package d1;

import j$.util.Objects;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1273d;

    public j(int i4, int i5, long j4, long j5) {
        this.f1270a = i4;
        this.f1271b = i5;
        this.f1272c = j4;
        this.f1273d = j5;
    }

    public static j a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            j jVar = new j(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return jVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f1270a);
            dataOutputStream.writeInt(this.f1271b);
            dataOutputStream.writeLong(this.f1272c);
            dataOutputStream.writeLong(this.f1273d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f1271b == jVar.f1271b && this.f1272c == jVar.f1272c && this.f1270a == jVar.f1270a && this.f1273d == jVar.f1273d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f1271b), Long.valueOf(this.f1272c), Integer.valueOf(this.f1270a), Long.valueOf(this.f1273d));
    }
}
