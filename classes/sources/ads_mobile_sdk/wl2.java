package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wl2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ e12 c;
    public final /* synthetic */ im2 d;
    public final /* synthetic */ om2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl2(boolean z, e12 e12Var, im2 im2Var, om2 om2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = z;
        this.c = e12Var;
        this.d = im2Var;
        this.e = om2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new wl2(this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            if (this.b || this.c.a == null) {
                im2 im2Var = this.d;
                om2 om2Var = this.e;
                this.a = 1;
                im2Var.getClass();
                obj = im2.b(im2Var, om2Var, (r10) this);
                if (obj == objF) {
                    return objF;
                }
            }
            return j03.a;
        }
        if (i != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        return j03.a;
    }
}
