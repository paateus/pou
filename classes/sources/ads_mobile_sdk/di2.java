package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class di2 extends t71 implements lm0 {
    public final /* synthetic */ fi2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di2(fi2 fi2Var) {
        super(0);
        this.a = fi2Var;
    }

    public final Object invoke() {
        ii2 ii2Var;
        Context context = this.a.b;
        ii2 ii2Var2 = ii2.h;
        synchronized (ii2.class) {
            try {
                if (ii2.h == null) {
                    ii2.h = new ii2(context);
                }
                ii2Var = ii2.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ii2Var;
    }
}
