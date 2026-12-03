package com.fyber.inneractive.sdk.flow.promo.ignite;

import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f extends com.fyber.inneractive.sdk.flow.promo.c implements View.OnApplyWindowInsetsListener {
    public f(com.fyber.inneractive.sdk.flow.promo.controller.webview.a aVar) {
        super(aVar);
    }

    public final void c() {
        if (Build.VERSION.SDK_INT >= 30) {
            setOnApplyWindowInsetsListener(this);
            requestApplyInsets();
        }
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (Build.VERSION.SDK_INT >= 30 && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout());
            int iMax = Math.max(insets.left, insets2.left);
            int iMax2 = Math.max(insets.right, insets2.right);
            int i = insets2.top;
            int iMax3 = Math.max(insets.bottom, insets2.bottom);
            if (iMax != marginLayoutParams.leftMargin || i != marginLayoutParams.topMargin || iMax2 != marginLayoutParams.rightMargin || iMax3 != marginLayoutParams.bottomMargin) {
                marginLayoutParams.setMargins(iMax, i, iMax2, iMax3);
                view.setLayoutParams(marginLayoutParams);
            }
        }
        return windowInsets;
    }
}
