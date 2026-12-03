package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class hg4 {
    public static int a(Context context, int i) {
        context.getClass();
        return (int) Math.ceil(TypedValue.applyDimension(1, i, d(context)));
    }

    public static lo1 b(Activity activity) {
        activity.getClass();
        activity.getClass();
        activity.getClass();
        Window window = activity.getWindow();
        View viewFindViewById = window != null ? window.findViewById(R.id.content) : null;
        lo1 lo1Var = viewFindViewById != null ? new lo1(Integer.valueOf(viewFindViewById.getTop()), Integer.valueOf(viewFindViewById.getBottom())) : new lo1(0, 0);
        int iIntValue = ((Number) lo1Var.a()).intValue();
        int iIntValue2 = ((Number) lo1Var.b()).intValue();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        Integer numValueOf = Integer.valueOf(dd1.d(iIntValue / displayMetrics.density));
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        return new lo1(numValueOf, Integer.valueOf(dd1.d(iIntValue2 / displayMetrics2.density)));
    }

    public static Rect c(Context context, Rect rect) {
        context.getClass();
        rect.getClass();
        int i = rect.left;
        context.getClass();
        int iD = dd1.d(i / d(context).density);
        int i2 = rect.top;
        context.getClass();
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        int iD2 = dd1.d(i2 / displayMetrics.density);
        float f = rect.right;
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        int iD3 = dd1.d(f / displayMetrics2.density);
        float f2 = rect.bottom;
        DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
        displayMetrics3.getClass();
        return new Rect(iD, iD2, iD3, dd1.d(f2 / displayMetrics3.density));
    }

    public static DisplayMetrics d(Context context) {
        context.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        return displayMetrics;
    }

    public static int e(Context context, int i) {
        context.getClass();
        return dd1.d(i / d(context).density);
    }

    public static lo1 f(Activity activity) {
        activity.getClass();
        activity.getClass();
        activity.getClass();
        Window window = activity.getWindow();
        View viewFindViewById = window != null ? window.findViewById(R.id.content) : null;
        lo1 lo1Var = viewFindViewById != null ? new lo1(Integer.valueOf(viewFindViewById.getWidth()), Integer.valueOf(viewFindViewById.getHeight())) : new lo1(0, 0);
        int iIntValue = ((Number) lo1Var.a()).intValue();
        int iIntValue2 = ((Number) lo1Var.b()).intValue();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        Integer numValueOf = Integer.valueOf(dd1.d(iIntValue / displayMetrics.density));
        DisplayMetrics displayMetrics2 = activity.getResources().getDisplayMetrics();
        displayMetrics2.getClass();
        return new lo1(numValueOf, Integer.valueOf(dd1.d(iIntValue2 / displayMetrics2.density)));
    }
}
