package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import k.b3;
import k.c3;
import k.d3;
import k.e3;
import k.f2;
import k.f3;
import k.g3;
import k.h2;
import k.h3;
import k.i3;
import k.j3;
import k.k3;
import k.m3;
import k.n3;
import k.p3;
import k.q;
import k0.f0;
import k0.w0;
import k3.p;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends f2 implements i.d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final k3 f297g0;
    public final Rect A;
    public final int[] B;
    public final int[] C;
    public final ImageView D;
    public final Drawable E;
    public final int F;
    public final int G;
    public final Intent H;
    public final Intent I;
    public final CharSequence J;
    public View.OnFocusChangeListener K;
    public View.OnClickListener L;
    public boolean M;
    public boolean N;
    public p0.b O;
    public boolean P;
    public CharSequence Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public CharSequence V;
    public boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f298a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public SearchableInfo f299b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Bundle f300c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final c3 f301d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c3 f302e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final WeakHashMap f303f0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchAutoComplete f304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f306r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f307s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f308t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f309u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f310v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f311w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f312x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public n3 f313y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f314z;

    public static class SearchAutoComplete extends q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SearchView f316f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f317g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f318h;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f318h = new d(this);
            this.f315e = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i4 = configuration.screenWidthDp;
            int i5 = configuration.screenHeightDp;
            if (i4 >= 960 && i5 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i4 < 600) {
                return (i4 < 640 || i5 < 480) ? 160 : 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            k3 k3Var = SearchView.f297g0;
            k3Var.getClass();
            k3.a();
            Method method = k3Var.f2779c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f315e <= 0 || super.enoughToFilter();
        }

        @Override // k.q, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f317g) {
                d dVar = this.f318h;
                removeCallbacks(dVar);
                post(dVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z3, int i4, Rect rect) {
            super.onFocusChanged(z3, i4, rect);
            SearchView searchView = this.f316f;
            searchView.y(searchView.N);
            searchView.post(searchView.f301d0);
            if (searchView.f304p.hasFocus()) {
                searchView.n();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i4, KeyEvent keyEvent) {
            if (i4 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f316f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i4, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z3) {
            super.onWindowFocusChanged(z3);
            if (z3 && this.f316f.hasFocus() && getVisibility() == 0) {
                this.f317g = true;
                Context context = getContext();
                k3 k3Var = SearchView.f297g0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z3) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.f318h;
            if (!z3) {
                this.f317g = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f317g = true;
                    return;
                }
                this.f317g = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f316f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i4) {
            super.setThreshold(i4);
            this.f315e = i4;
        }
    }

    static {
        k3 k3Var = null;
        if (Build.VERSION.SDK_INT < 29) {
            k3 k3Var2 = new k3();
            k3Var2.f2777a = null;
            k3Var2.f2778b = null;
            k3Var2.f2779c = null;
            k3.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                k3Var2.f2777a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                k3Var2.f2778b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                k3Var2.f2779c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            k3Var = k3Var2;
        }
        f297g0 = k3Var;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f304p;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // i.d
    public final void b() {
        if (this.W) {
            return;
        }
        this.W = true;
        SearchAutoComplete searchAutoComplete = this.f304p;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f298a0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.S = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f304p;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.S = false;
    }

    @Override // i.d
    public final void e() {
        SearchAutoComplete searchAutoComplete = this.f304p;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.V = "";
        clearFocus();
        y(true);
        searchAutoComplete.setImeOptions(this.f298a0);
        this.W = false;
    }

    public int getImeOptions() {
        return this.f304p.getImeOptions();
    }

    public int getInputType() {
        return this.f304p.getInputType();
    }

    public int getMaxWidth() {
        return this.T;
    }

    public CharSequence getQuery() {
        return this.f304p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f299b0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.J : getContext().getText(this.f299b0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.G;
    }

    public int getSuggestionRowLayout() {
        return this.F;
    }

    public p0.b getSuggestionsAdapter() {
        return this.O;
    }

    public final Intent l(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.V);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f300c0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f299b0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f300c0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void n() {
        int i4 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f304p;
        if (i4 >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        k3 k3Var = f297g0;
        k3Var.getClass();
        k3.a();
        Method method = k3Var.f2777a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        k3Var.getClass();
        k3.a();
        Method method2 = k3Var.f2778b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f304p;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.M) {
            clearFocus();
            y(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f301d0);
        post(this.f302e0);
        super.onDetachedFromWindow();
    }

    @Override // k.f2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        super.onLayout(z3, i4, i5, i6, i7);
        if (z3) {
            int[] iArr = this.B;
            SearchAutoComplete searchAutoComplete = this.f304p;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.C;
            getLocationInWindow(iArr2);
            int i8 = iArr[1] - iArr2[1];
            int i9 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i9;
            int height = searchAutoComplete.getHeight() + i8;
            Rect rect = this.f314z;
            rect.set(i9, i8, width, height);
            int i10 = rect.left;
            int i11 = rect.right;
            int i12 = i7 - i5;
            Rect rect2 = this.A;
            rect2.set(i10, 0, i11, i12);
            n3 n3Var = this.f313y;
            if (n3Var == null) {
                n3 n3Var2 = new n3(rect2, rect, searchAutoComplete);
                this.f313y = n3Var2;
                setTouchDelegate(n3Var2);
            } else {
                n3Var.f2843b.set(rect2);
                Rect rect3 = n3Var.f2845d;
                rect3.set(rect2);
                int i13 = -n3Var.f2846e;
                rect3.inset(i13, i13);
                n3Var.f2844c.set(rect);
            }
        }
    }

    @Override // k.f2, android.view.View
    public final void onMeasure(int i4, int i5) {
        int i6;
        if (this.N) {
            super.onMeasure(i4, i5);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            int i7 = this.T;
            size = i7 > 0 ? Math.min(i7, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.T;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i6 = this.T) > 0) {
            size = Math.min(i6, size);
        }
        int mode2 = View.MeasureSpec.getMode(i5);
        int size2 = View.MeasureSpec.getSize(i5);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m3 m3Var = (m3) parcelable;
        super.onRestoreInstanceState(m3Var.f4315c);
        y(m3Var.f2815e);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        m3 m3Var = new m3(super.onSaveInstanceState());
        m3Var.f2815e = this.N;
        return m3Var;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        post(this.f301d0);
    }

    public final void p(int i4) {
        int position;
        String strH;
        Cursor cursor = this.O.f4015c;
        if (cursor != null && cursor.moveToPosition(i4)) {
            Intent intentL = null;
            try {
                int i5 = p3.f2872x;
                String strH2 = p3.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f299b0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = p3.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f299b0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = p3.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentL = l(strH2, strH3 == null ? null : Uri.parse(strH3), p3.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), p3.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e4) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e4);
            }
            if (intentL != null) {
                try {
                    getContext().startActivity(intentL);
                } catch (RuntimeException e5) {
                    Log.e("SearchView", "Failed launch activity: " + intentL, e5);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f304p;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void q(int i4) {
        Editable text = this.f304p.getText();
        Cursor cursor = this.O.f4015c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i4)) {
            setQuery(text);
            return;
        }
        String strC = this.O.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    public final void r(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i4, Rect rect) {
        if (this.S || !isFocusable()) {
            return false;
        }
        if (this.N) {
            return super.requestFocus(i4, rect);
        }
        boolean zRequestFocus = this.f304p.requestFocus(i4, rect);
        if (zRequestFocus) {
            y(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        SearchAutoComplete searchAutoComplete = this.f304p;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f299b0 != null) {
            getContext().startActivity(l("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f300c0 = bundle;
    }

    public void setIconified(boolean z3) {
        if (z3) {
            o();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.f304p;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.L;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z3) {
        if (this.M == z3) {
            return;
        }
        this.M = z3;
        y(z3);
        v();
    }

    public void setImeOptions(int i4) {
        this.f304p.setImeOptions(i4);
    }

    public void setInputType(int i4) {
        this.f304p.setInputType(i4);
    }

    public void setMaxWidth(int i4) {
        this.T = i4;
        requestLayout();
    }

    public void setOnCloseListener(h3 h3Var) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.K = onFocusChangeListener;
    }

    public void setOnQueryTextListener(i3 i3Var) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.L = onClickListener;
    }

    public void setOnSuggestionListener(j3 j3Var) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.Q = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z3) {
        this.R = z3;
        p0.b bVar = this.O;
        if (bVar instanceof p3) {
            ((p3) bVar).f2881p = z3 ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f299b0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f304p;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f299b0.getImeOptions());
            int inputType = this.f299b0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f299b0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            p0.b bVar = this.O;
            if (bVar != null) {
                bVar.b(null);
            }
            if (this.f299b0.getSuggestAuthority() != null) {
                p3 p3Var = new p3(getContext(), this, this.f299b0, this.f303f0);
                this.O = p3Var;
                searchAutoComplete.setAdapter(p3Var);
                ((p3) this.O).f2881p = this.R ? 2 : 1;
            }
            v();
        }
        SearchableInfo searchableInfo2 = this.f299b0;
        boolean z3 = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f299b0.getVoiceSearchLaunchWebSearch()) {
                intent = this.H;
            } else if (this.f299b0.getVoiceSearchLaunchRecognizer()) {
                intent = this.I;
            }
            if (intent != null) {
                z3 = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.U = z3;
        if (z3) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        y(this.N);
    }

    public void setSubmitButtonEnabled(boolean z3) {
        this.P = z3;
        y(this.N);
    }

    public void setSuggestionsAdapter(p0.b bVar) {
        this.O = bVar;
        this.f304p.setAdapter(bVar);
    }

    public final void t() {
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f304p.getText());
        if (!z4 && (!this.M || this.W)) {
            z3 = false;
        }
        int i4 = z3 ? 0 : 8;
        ImageView imageView = this.f310v;
        imageView.setVisibility(i4);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(z4 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void u() {
        int[] iArr = this.f304p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f306r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f307s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z3 = this.M;
        SearchAutoComplete searchAutoComplete = this.f304p;
        CharSequence charSequence2 = charSequence;
        if (z3) {
            Drawable drawable = this.E;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final void w() {
        this.f307s.setVisibility(((this.P || this.U) && !this.N && (this.f309u.getVisibility() == 0 || this.f311w.getVisibility() == 0)) ? 0 : 8);
    }

    public final void x(boolean z3) {
        boolean z4 = this.P;
        this.f309u.setVisibility((!z4 || !(z4 || this.U) || this.N || !hasFocus() || (!z3 && this.U)) ? 8 : 0);
    }

    public final void y(boolean z3) {
        this.N = z3;
        int i4 = 8;
        int i5 = z3 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f304p.getText());
        this.f308t.setVisibility(i5);
        x(!zIsEmpty);
        this.f305q.setVisibility(z3 ? 8 : 0);
        ImageView imageView = this.D;
        imageView.setVisibility((imageView.getDrawable() == null || this.M) ? 8 : 0);
        t();
        if (this.U && !this.N && zIsEmpty) {
            this.f309u.setVisibility(8);
            i4 = 0;
        }
        this.f311w.setVisibility(i4);
        w();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.f314z = new Rect();
        this.A = new Rect();
        this.B = new int[2];
        this.C = new int[2];
        int i5 = 0;
        this.f301d0 = new c3(this, i5);
        this.f302e0 = new c3(this, 1);
        this.f303f0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        f3 f3Var = new f3(this);
        g3 g3Var = new g3(this, i5);
        h2 h2Var = new h2(1, this);
        b3 b3Var = new b3(this, 0);
        int[] iArr = e.a.f1342u;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        f.c cVar = new f.c(context, typedArrayObtainStyledAttributes);
        w0.k(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i4);
        LayoutInflater.from(context).inflate(cVar.r(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f304p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f305q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f306r = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f307s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f308t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f309u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f310v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f311w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.D = imageView5;
        f0.q(viewFindViewById, cVar.m(20));
        f0.q(viewFindViewById2, cVar.m(25));
        imageView.setImageDrawable(cVar.m(23));
        imageView2.setImageDrawable(cVar.m(15));
        imageView3.setImageDrawable(cVar.m(12));
        imageView4.setImageDrawable(cVar.m(28));
        imageView5.setImageDrawable(cVar.m(23));
        this.E = cVar.m(22);
        p.r(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.F = cVar.r(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.G = cVar.r(13, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(b3Var);
        searchAutoComplete.setOnEditorActionListener(f3Var);
        searchAutoComplete.setOnItemClickListener(g3Var);
        searchAutoComplete.setOnItemSelectedListener(h2Var);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new d3(this));
        setIconifiedByDefault(cVar.i(18, true));
        int iL = cVar.l(2, -1);
        if (iL != -1) {
            setMaxWidth(iL);
        }
        this.J = cVar.t(14);
        this.Q = cVar.t(21);
        int iP = cVar.p(6, -1);
        if (iP != -1) {
            setImeOptions(iP);
        }
        int iP2 = cVar.p(5, -1);
        if (iP2 != -1) {
            setInputType(iP2);
        }
        setFocusable(cVar.i(1, true));
        cVar.x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f312x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e3(0, this));
        }
        y(this.M);
        v();
    }
}
