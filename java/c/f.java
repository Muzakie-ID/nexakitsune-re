package c;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e2.a f684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f685d;

    public f(Object obj, Serializable serializable, e2.a aVar, int i4) {
        this.f682a = i4;
        this.f685d = obj;
        this.f683b = serializable;
        this.f684c = aVar;
    }

    @Override // c.d
    public final void a(Object obj) throws Exception {
        int i4 = this.f682a;
        e2.a aVar = this.f684c;
        Object obj2 = this.f685d;
        Serializable serializable = this.f683b;
        switch (i4) {
            case 0:
                i iVar = (i) obj2;
                String str = (String) serializable;
                Integer num = (Integer) iVar.f691b.get(str);
                if (num != null) {
                    iVar.f693d.add(str);
                    try {
                        ((i) obj2).b(num.intValue(), aVar, obj);
                        return;
                    } catch (Exception e4) {
                        iVar.f693d.remove(str);
                        throw e4;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            case 1:
                i iVar2 = (i) obj2;
                String str2 = (String) serializable;
                Integer num2 = (Integer) iVar2.f691b.get(str2);
                if (num2 != null) {
                    iVar2.f693d.add(str2);
                    try {
                        ((i) obj2).b(num2.intValue(), aVar, obj);
                        return;
                    } catch (Exception e5) {
                        iVar2.f693d.remove(str2);
                        throw e5;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                d dVar = (d) ((AtomicReference) serializable).get();
                if (dVar == null) {
                    throw new IllegalStateException("Operation cannot be started before fragment is in created state");
                }
                dVar.a(obj);
                return;
        }
    }

    @Override // c.d
    public final void b() {
        int i4 = this.f682a;
        Object obj = this.f685d;
        Serializable serializable = this.f683b;
        switch (i4) {
            case 0:
                ((i) obj).f((String) serializable);
                break;
            case 1:
                ((i) obj).f((String) serializable);
                break;
            default:
                d dVar = (d) ((AtomicReference) serializable).getAndSet(null);
                if (dVar != null) {
                    dVar.b();
                }
                break;
        }
    }
}
