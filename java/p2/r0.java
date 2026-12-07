package p2;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public static GradientDrawable a(Context context, int i4, float f4) {
        int iD = d(context, "border");
        g2.j.q(context, "ctx");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i4);
        gradientDrawable.setCornerRadius(b(context, f4));
        int iB = b(context, 1.0f);
        if (iB < 1) {
            iB = 1;
        }
        gradientDrawable.setStroke(iB, iD);
        return gradientDrawable;
    }

    public static int b(Context context, float f4) {
        g2.j.q(context, "ctx");
        return (int) (f4 * context.getResources().getDisplayMetrics().density);
    }

    public static TextView c(Context context, String str, int i4) {
        g2.j.q(context, "ctx");
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(i4);
        textView.setTextSize(11.5f);
        textView.setTypeface(textView.getTypeface(), 1);
        textView.setGravity(17);
        textView.setPadding(b(context, 12.0f), b(context, 6.0f), b(context, 12.0f), b(context, 6.0f));
        textView.setBackground(a(context, d(context, "surface_variant"), 8.0f));
        return textView;
    }

    public static int d(Context context, String str) {
        g2.j.q(context, "ctx");
        return context.getResources().getColor(context.getResources().getIdentifier(str, "color", context.getPackageName()), context.getTheme());
    }
}
