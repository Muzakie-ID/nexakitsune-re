package i;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f2186f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f2188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f2189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f2190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f2191e;

    public f(Context context, int i4) {
        super(context);
        this.f2187a = i4;
    }

    public final void a(Configuration configuration) {
        if (this.f2191e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f2190d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f2190d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f2188b == null) {
            this.f2188b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f2188b.setTo(theme);
            }
        }
        this.f2188b.applyStyle(this.f2187a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f2191e == null) {
            Configuration configuration = this.f2190d;
            if (configuration == null) {
                this.f2191e = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f2186f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = 0.0f;
                        f2186f = configuration2;
                    }
                    if (configuration.equals(f2186f)) {
                        this.f2191e = super.getResources();
                    }
                }
                this.f2191e = e.a(this, this.f2190d).getResources();
            }
        }
        return this.f2191e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f2189c == null) {
            this.f2189c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f2189c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f2188b;
        if (theme != null) {
            return theme;
        }
        if (this.f2187a == 0) {
            this.f2187a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f2188b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i4) {
        if (this.f2187a != i4) {
            this.f2187a = i4;
            b();
        }
    }
}
