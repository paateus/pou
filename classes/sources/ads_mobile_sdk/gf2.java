package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gf2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ o50 b;
    public final /* synthetic */ vf2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf2(o50 o50Var, vf2 vf2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = o50Var;
        this.c = vf2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new gf2(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new gf2(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            o50 o50Var = this.b;
            this.a = 1;
            obj = o50Var.G(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        r31 r31Var = (r31) obj;
        g41 g41VarB = r31Var != null ? r31Var.b() : null;
        if (g41VarB != null) {
            g41VarB.u = this.c.h;
        }
        return j03.a;
    }
}
