package o2;

import android.app.Dialog;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import com.nexa_kitsune.DraftCleaner;
import com.nexa_kitsune.MediaHelper;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f3771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Dialog f3772i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Context context, Dialog dialog, v2.e eVar) {
        super(eVar);
        this.f3771h = context;
        this.f3772i = dialog;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        return new m1(this.f3771h, this.f3772i, eVar);
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        return ((m1) a((k3.n) obj, (v2.e) obj2)).h(s2.g.f4412a);
    }

    @Override // x2.a
    public final Object h(Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
        Context context;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        w2.a aVar = w2.a.f4952c;
        int i10 = this.f3770g;
        s2.g gVar = s2.g.f4412a;
        boolean z3 = true;
        if (i10 != 0) {
            if (i10 == 1) {
                e2.a.m0(obj);
            }
            if (i10 == 2) {
                e2.a.m0(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e2.a.m0(obj);
        StringBuilder sb = new StringBuilder("{");
        Iterator it = MediaHelper.f1144e.entrySet().iterator();
        boolean z4 = true;
        while (true) {
            boolean zHasNext = it.hasNext();
            context = this.f3771h;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (!z4) {
                sb.append(",");
            }
            if (j3.m.E0(str2, ".mp4", z3)) {
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(str2);
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    i6 = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : 1080;
                    try {
                        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                        i7 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : 1920;
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception unused) {
                            i8 = i7;
                            i9 = i6;
                            i6 = i9;
                            i7 = i8;
                        }
                    } catch (Exception unused2) {
                        i9 = i6;
                        i8 = 1080;
                    }
                } catch (Exception unused3) {
                    i8 = 1080;
                    i9 = 1080;
                }
            } else {
                try {
                    File file = new File(context.getCacheDir(), "dim_img_" + str2.hashCode() + ".jpg");
                    if (!file.exists() || file.length() == 0) {
                        MediaHelper.f1140a.nativeExecuteRoot("su -mm -c 'cat \"" + str2 + "\" > \"" + file.getAbsolutePath() + "\"'");
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                    int i11 = options.outWidth;
                    if (i11 <= 0) {
                        i11 = 1080;
                    }
                    try {
                        int i12 = options.outHeight;
                        i7 = i12 > 0 ? i12 : 1080;
                        try {
                            int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 1);
                            if (attributeInt == 6 || attributeInt == 8) {
                                i6 = i7;
                                i7 = i11;
                            } else {
                                i6 = i11;
                            }
                        } catch (Exception unused4) {
                            i4 = i7;
                            i5 = i11;
                            i6 = i5;
                            i7 = i4;
                        }
                    } catch (Exception unused5) {
                        i5 = i11;
                        i4 = 1080;
                    }
                } catch (Exception unused6) {
                    i4 = 1080;
                    i5 = 1080;
                }
            }
            sb.append("\"");
            sb.append(j3.m.S0(j3.m.S0(str, "\\", "\\\\"), "\"", "\\\""));
            sb.append("\":{\"path\":\"");
            sb.append(j3.m.S0(j3.m.S0(str2, "\\", "\\\\"), "\"", "\\\""));
            sb.append("\",\"width\":");
            sb.append(i6);
            sb.append(",\"height\":");
            sb.append(i7);
            sb.append("}");
            z4 = false;
            z3 = true;
        }
        sb.append("}");
        MediaHelper mediaHelper = MediaHelper.f1140a;
        String str3 = MediaHelper.f1142c;
        String string = sb.toString();
        g2.j.p(string, "toString(...)");
        String strNativeReplaceMediaBatch = mediaHelper.nativeReplaceMediaBatch(str3, string);
        if (g2.j.d(strNativeReplaceMediaBatch, "ERROR")) {
            p3.d dVar = k3.v.f3437a;
            k3.t0 t0Var = o3.m.f3951a;
            k1 k1Var = new k1(context, null);
            this.f3770g = 1;
            return e2.a.o0(t0Var, k1Var, this) == aVar ? aVar : gVar;
        }
        String str4 = MediaHelper.f1148i;
        String str5 = "/data/data/com.lemon.lvoverseas/files/newdrafts/" + str4 + "/" + str4 + ".json";
        File file2 = new File(context.getCacheDir(), "temp_media.json");
        e2.a.p0(file2, strNativeReplaceMediaBatch);
        boolean zNativeExecuteRoot = mediaHelper.nativeExecuteRoot("su -mm -c 'cat \"" + file2.getAbsolutePath() + "\" > \"" + str5 + "\" && chmod 666 \"" + str5 + "\"'");
        d3.k kVar = new d3.k();
        if (zNativeExecuteRoot) {
            kVar.f1318c = DraftCleaner.f1118a.bersihkanDraftNative();
        }
        MediaHelper.f1142c = strNativeReplaceMediaBatch;
        MediaHelper.f1143d = mediaHelper.nativeGetMediaPaths(strNativeReplaceMediaBatch);
        p3.d dVar2 = k3.v.f3437a;
        k3.t0 t0Var2 = o3.m.f3951a;
        l1 l1Var = new l1(zNativeExecuteRoot, kVar, this.f3771h, this.f3772i, null);
        this.f3770g = 2;
        return e2.a.o0(t0Var2, l1Var, this) == aVar ? aVar : gVar;
    }
}
