package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kp3 extends lt2 implements bn0 {
    public final /* synthetic */ lp3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp3(lp3 lp3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = lp3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new kp3(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new kp3(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        gp3 gp3Var = (gp3) this.a.c;
        h2 h2Var = gp3Var.b.q0;
        if (h2Var == h2.g) {
            o20 o20Var = gp3Var.a;
            vo3 vo3Var = new vo3(gp3Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(vo3Var, null), 2, (Object) null);
        } else if (h2Var == h2.f) {
            o20 o20Var2 = gp3Var.a;
            wo3 wo3Var = new wo3(gp3Var, null);
            sb0 sb0Var2 = sb0.a;
            o20Var2.getClass();
            sb0Var2.getClass();
            gp3Var.g = zn.d(o20Var2, sb0Var2, (s20) null, new ws3(wo3Var, null), 2, (Object) null);
        }
        return j03.a;
    }
}
