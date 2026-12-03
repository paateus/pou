package com.fyber.inneractive.sdk.util;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ boolean a;

    public m(boolean z) {
        this.a = z;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout());
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        int i = this.a ? 2 : 0;
        int iA = o.a();
        if (iA == 1) {
            view.setPadding(insets.left, 0, insets2.right, insets2.bottom);
            return windowInsets;
        }
        if (iA == 2) {
            view.setPadding(0, insets.bottom, 0, insets2.bottom);
            return windowInsets;
        }
        if (iA != 3) {
            view.setPadding(0, insets.top, 0, insets2.bottom + i);
            return windowInsets;
        }
        view.setPadding(insets2.left, 0, insets.right, insets2.bottom);
        return windowInsets;
    }
}
