package ads_mobile_sdk;

import android.view.InputEvent;
import defpackage.o44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fa {
    public static final Object b = new Object();
    public static fa c;
    public final ia a;

    public fa(id0 id0Var) {
        this.a = id0Var.a();
    }

    public final void a(InputEvent inputEvent) {
        wj3 wj3Var = this.a.b;
        o44 o44Var = (o44) wj3Var.f.get();
        if (o44Var == null) {
            wj3Var.e.b(lq0.EVENT_ID_EARLY_INPUT_EVENT);
        } else {
            o44Var.a(inputEvent);
        }
    }
}
