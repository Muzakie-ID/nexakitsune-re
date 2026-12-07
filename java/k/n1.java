package k;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends m1 {
    @Override // k.m1, k.o1
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // k.o1
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
