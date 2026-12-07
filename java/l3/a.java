package l3;

import android.os.Looper;
import java.util.List;
import k3.t0;
import o3.l;

/* JADX INFO: loaded from: classes.dex */
public final class a implements l {
    @Override // o3.l
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // o3.l
    public t0 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new d(e.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // o3.l
    public int c() {
        return 1073741823;
    }
}
