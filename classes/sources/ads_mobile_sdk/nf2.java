package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nf2 extends lt2 implements bn0 {
    public final /* synthetic */ vf2 a;
    public final /* synthetic */ defpackage.lv3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf2(vf2 vf2Var, defpackage.lv3 lv3Var, r10 r10Var) {
        super(2, r10Var);
        this.a = vf2Var;
        this.b = lv3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new nf2(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new nf2(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        kd2 kd2Var = this.a.f;
        defpackage.lv3 lv3Var = this.b;
        kd2Var.getClass();
        lv3Var.getClass();
        return (j03) kd2Var.f.b("FinishOmidSession", new zc2(lv3Var));
    }
}
