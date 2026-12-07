package k;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class p3 extends p0.b implements View.OnClickListener {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f2872x = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LayoutInflater f2875j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SearchView f2876k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SearchableInfo f2877l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Context f2878m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final WeakHashMap f2879n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2880o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2881p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ColorStateList f2882q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2883r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2887v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2888w;

    public p3(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f4014b = true;
        this.f4015c = null;
        this.f4013a = false;
        this.f4016d = -1;
        this.f4017e = new p0.a(this);
        this.f4018f = new k2(1, this);
        this.f2874i = suggestionRowLayout;
        this.f2873h = suggestionRowLayout;
        this.f2875j = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f2881p = 1;
        this.f2883r = -1;
        this.f2884s = -1;
        this.f2885t = -1;
        this.f2886u = -1;
        this.f2887v = -1;
        this.f2888w = -1;
        this.f2876k = searchView;
        this.f2877l = searchableInfo;
        this.f2880o = searchView.getSuggestionCommitIconResId();
        this.f2878m = context;
        this.f2879n = weakHashMap;
    }

    public static String h(Cursor cursor, int i4) {
        if (i4 == -1) {
            return null;
        }
        try {
            return cursor.getString(i4);
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e4);
            return null;
        }
    }

    @Override // p0.b
    public final void a(View view, Cursor cursor) {
        int i4;
        Drawable drawableF;
        CharSequence charSequenceH;
        o3 o3Var = (o3) view.getTag();
        int i5 = this.f2888w;
        int i6 = i5 != -1 ? cursor.getInt(i5) : 0;
        TextView textView = o3Var.f2854a;
        if (textView != null) {
            String strH = h(cursor, this.f2883r);
            textView.setText(strH);
            if (TextUtils.isEmpty(strH)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.f2878m;
        TextView textView2 = o3Var.f2855b;
        if (textView2 != null) {
            String strH2 = h(cursor, this.f2885t);
            if (strH2 != null) {
                if (this.f2882q == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(R.attr.textColorSearchUrl, typedValue, true);
                    this.f2882q = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strH2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f2882q, null), 0, strH2.length(), 33);
                charSequenceH = spannableString;
            } else {
                charSequenceH = h(cursor, this.f2884s);
            }
            if (TextUtils.isEmpty(charSequenceH)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequenceH);
            if (TextUtils.isEmpty(charSequenceH)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView = o3Var.f2856c;
        if (imageView != null) {
            int i7 = this.f2886u;
            if (i7 == -1) {
                drawableF = null;
            } else {
                drawableF = f(cursor.getString(i7));
                if (drawableF == null) {
                    ComponentName searchActivity = this.f2877l.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap weakHashMap = this.f2879n;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(strFlattenToShortString);
                        drawableF = constantState == null ? null : constantState.newDrawable(context.getResources());
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + searchActivity.flattenToShortString());
                                    drawableF = null;
                                } else {
                                    drawableF = drawable;
                                }
                            } else {
                                drawableF = null;
                            }
                        } catch (PackageManager.NameNotFoundException e4) {
                            Log.w("SuggestionsAdapter", e4.toString());
                        }
                        weakHashMap.put(strFlattenToShortString, drawableF == null ? null : drawableF.getConstantState());
                    }
                    if (drawableF == null) {
                        drawableF = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableF);
            if (drawableF == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableF.setVisible(false, false);
                drawableF.setVisible(true, false);
            }
        }
        ImageView imageView2 = o3Var.f2857d;
        if (imageView2 == null) {
            i4 = 1;
        } else {
            int i8 = this.f2887v;
            Drawable drawableF2 = i8 == -1 ? null : f(cursor.getString(i8));
            imageView2.setImageDrawable(drawableF2);
            if (drawableF2 == null) {
                imageView2.setVisibility(8);
                i4 = 1;
            } else {
                imageView2.setVisibility(0);
                drawableF2.setVisible(false, false);
                i4 = 1;
                drawableF2.setVisible(true, false);
            }
        }
        int i9 = this.f2881p;
        ImageView imageView3 = o3Var.f2858e;
        if (i9 != 2 && (i9 != i4 || (i6 & 1) == 0)) {
            imageView3.setVisibility(8);
            return;
        }
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(this);
    }

    @Override // p0.b
    public final void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f2883r = cursor.getColumnIndex("suggest_text_1");
                this.f2884s = cursor.getColumnIndex("suggest_text_2");
                this.f2885t = cursor.getColumnIndex("suggest_text_2_url");
                this.f2886u = cursor.getColumnIndex("suggest_icon_1");
                this.f2887v = cursor.getColumnIndex("suggest_icon_2");
                this.f2888w = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e4);
        }
    }

    @Override // p0.b
    public final String c(Cursor cursor) {
        String strH;
        String strH2;
        if (cursor == null) {
            return null;
        }
        String strH3 = h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strH3 != null) {
            return strH3;
        }
        SearchableInfo searchableInfo = this.f2877l;
        if (searchableInfo.shouldRewriteQueryFromData() && (strH2 = h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strH2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strH = h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strH;
    }

    @Override // p0.b
    public final View d(ViewGroup viewGroup) {
        View viewInflate = this.f2875j.inflate(this.f2873h, viewGroup, false);
        viewInflate.setTag(new o3(viewInflate));
        ((ImageView) viewInflate.findViewById(R.id.edit_query)).setImageResource(this.f2880o);
        return viewInflate;
    }

    public final Drawable e(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f2878m.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    public final Drawable f(String str) {
        Drawable drawableE = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i4 = Integer.parseInt(str);
                String str2 = "android.resource://" + this.f2878m.getPackageName() + "/" + i4;
                Drawable.ConstantState constantState = (Drawable.ConstantState) this.f2879n.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Context context = this.f2878m;
                Object obj = b0.e.f632a;
                Drawable drawableB = b0.c.b(context, i4);
                if (drawableB != null) {
                    this.f2879n.put(str2, drawableB.getConstantState());
                }
                return drawableB;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) this.f2879n.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableE = e(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = this.f2878m.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e4) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e4);
                            }
                            drawableE = drawableCreateFromStream;
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e5) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e5);
                            }
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e6) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e6.getMessage());
                }
                if (drawableE != null) {
                    this.f2879n.put(str, drawableE.getConstantState());
                }
            }
        }
        return drawableE;
    }

    public final Cursor g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f2878m.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // p0.b, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i4, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View viewInflate = this.f2875j.inflate(this.f2874i, viewGroup, false);
            if (viewInflate != null) {
                ((o3) viewInflate.getTag()).f2854a.setText(e4.toString());
            }
            return viewInflate;
        }
    }

    @Override // p0.b, android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i4, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View viewD = d(viewGroup);
            ((o3) viewD.getTag()).f2854a.setText(e4.toString());
            return viewD;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f4015c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f4015c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f2876k.r((CharSequence) tag);
        }
    }
}
