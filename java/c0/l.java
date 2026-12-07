package c0;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f732c;

    public l(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f730a = colorStateList;
        this.f731b = configuration;
        this.f732c = theme == null ? 0 : theme.hashCode();
    }
}
