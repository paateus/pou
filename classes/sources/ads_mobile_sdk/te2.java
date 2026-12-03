package ads_mobile_sdk;

import defpackage.ig4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class te2 extends lt2 implements nm0 {
    public final /* synthetic */ ze2 a;
    public final /* synthetic */ aq1 b;
    public final /* synthetic */ ig4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te2(ze2 ze2Var, aq1 aq1Var, ig4 ig4Var, r10 r10Var) {
        super(1, r10Var);
        this.a = ze2Var;
        this.b = aq1Var;
        this.c = ig4Var;
    }

    public final r10 create(r10 r10Var) {
        return new te2(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        kd2 kd2Var = this.a.c;
        aq1 aq1Var = this.b;
        ig4 ig4Var = this.c;
        kd2Var.getClass();
        aq1Var.getClass();
        ig4Var.getClass();
        return (j03) kd2Var.f.b("FinishJavaScriptSessionService", new ad2(aq1Var, ig4Var));
    }
}
