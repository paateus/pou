package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dd3 extends lt2 implements bn0 {
    public final /* synthetic */ ed3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd3(ed3 ed3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = ed3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new dd3(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new dd3(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ed3 ed3Var = this.a;
        defpackage.yi3 yi3Var = ed3Var.i;
        if (yi3Var != null) {
            int i = ed3Var.h;
            if1 if1Var = (if1) yi3Var;
            ex0 ex0Var = if1Var.i;
            if (i == ((Number) ex0Var.a("gads:inspector:shake_count", defpackage.hh3.a(ex0Var, "gads:inspector:shake_count", "key", 3), yr.f)).intValue()) {
                o20 o20Var = if1Var.d;
                pe1 pe1Var = new pe1(if1Var, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(pe1Var, null), 2, (Object) null);
            }
        }
        return j03.a;
    }
}
