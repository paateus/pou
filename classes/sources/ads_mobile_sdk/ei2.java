package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ei2 extends t71 implements lm0 {
    public final /* synthetic */ fi2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei2(fi2 fi2Var) {
        super(0);
        this.a = fi2Var;
    }

    public final Object invoke() {
        ki2 ki2Var;
        Context context = this.a.b;
        ki2 ki2Var2 = ki2.h;
        synchronized (ki2.class) {
            try {
                if (ki2.h == null) {
                    ki2.h = new ki2(context);
                }
                ki2Var = ki2.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ki2Var;
    }
}
