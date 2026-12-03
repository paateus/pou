package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fi2 {
    public final ex0 a;
    public final Context b;
    public final defpackage.g81 c;
    public final defpackage.g81 d;
    public final defpackage.g81 e;

    public fi2(Context context, ex0 ex0Var) {
        ex0Var.getClass();
        context.getClass();
        this.a = ex0Var;
        this.b = context;
        this.c = i81.a(new di2(this));
        this.d = i81.a(new ei2(this));
        this.e = i81.a(new ci2(this));
    }

    public final void a() {
        try {
            Object value = this.c.getValue();
            value.getClass();
            ii2 ii2Var = (ii2) ((defpackage.lq3) value);
            ii2Var.getClass();
            synchronized (ii2.class) {
                ii2Var.f.a(ii2Var.c);
                ii2Var.f.a(ii2Var.a);
            }
        } catch (Exception e) {
            xs3.a("Exception while clearing PAIDV1", e, 4);
        }
    }

    public final void b() {
        try {
            Object value = this.d.getValue();
            value.getClass();
            ki2 ki2Var = (ki2) ((defpackage.iu3) value);
            ki2Var.getClass();
            synchronized (ki2.class) {
                try {
                    x41 x41Var = ki2Var.f;
                    if (x41Var.b.contains(ki2Var.a)) {
                        ki2Var.f.a(ki2Var.c);
                        ki2Var.f.a(ki2Var.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            xs3.a("Exception while clearing PAIDV2", e, 4);
        }
    }
}
