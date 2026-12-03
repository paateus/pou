package ads_mobile_sdk;

import defpackage.op3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hx0 extends lt2 implements bn0 {
    public final /* synthetic */ ix0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx0(ix0 ix0Var, r10 r10Var) {
        super(2, r10Var);
        this.a = ix0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new hx0(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new hx0(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ix0 ix0Var = this.a;
        op3 op3Var = ix0Var.m;
        if (op3Var != null) {
            int i = ix0Var.j;
            if1 if1Var = (if1) op3Var;
            ex0 ex0Var = if1Var.i;
            if (i == ((Number) ex0Var.a("gads:inspector:flick_count", defpackage.hh3.a(ex0Var, "gads:inspector:flick_count", "key", 2), yr.f)).intValue()) {
                o20 o20Var = if1Var.d;
                oe1 oe1Var = new oe1(if1Var, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(oe1Var, null), 2, (Object) null);
            }
        }
        return j03.a;
    }
}
