package defpackage;

import ads_mobile_sdk.cf2;
import ads_mobile_sdk.l9;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l84 implements ViewTreeObserver.OnWindowFocusChangeListener {
    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        cf2.a().getClass();
        l9 l9Var = l9.d;
        boolean zA = l9Var.a();
        if (l9Var.b != zA) {
            l9Var.b = zA;
            if (l9Var.a) {
                l9Var.a(zA);
                e64 e64Var = l9Var.c;
                if (e64Var != null) {
                    e64Var.a(zA);
                }
            }
        }
    }
}
