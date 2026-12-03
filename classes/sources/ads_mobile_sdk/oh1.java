package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oh1 extends lt2 implements bn0 {
    public final /* synthetic */ th1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh1(th1 th1Var, r10 r10Var) {
        super(2, r10Var);
        this.a = th1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new oh1(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new oh1(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        dh1 dh1Var = this.a.h.b;
        if (dh1Var != null) {
            dh1Var.a = 3;
            if (dh1Var.e != null) {
                defpackage.gp3.a("Unbinding from service.");
                dh1Var.b.unbindService(dh1Var.e);
                dh1Var.e = null;
            }
            dh1Var.d = null;
        }
        return j03.a;
    }
}
