package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c01 extends h implements i20 {
    public final z94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c01(z94 z94Var) {
        super(i20.Ro);
        z94Var.getClass();
        this.a = z94Var;
    }

    public final void handleException(a20 a20Var, Throwable th) {
        a20Var.getClass();
        th.getClass();
        Splitter splitter = f01.a;
        f01.c("Uncaught exception on context " + a20Var + ": " + th, null);
        th.printStackTrace();
        try {
            ((as3) this.a).b(th);
        } catch (Throwable th2) {
            Splitter splitter2 = f01.a;
            f01.c("Failed to report untrapped exception: " + th2, null);
        }
    }
}
