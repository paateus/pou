package ads_mobile_sdk;

import ads_mobile_sdk.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class za3 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ cb3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za3(cb3 cb3Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = str;
        this.c = cb3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        za3 za3Var = new za3(this.c, this.b, r10Var);
        za3Var.a = obj;
        return za3Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((ua3) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ua3 ua3Var = (ua3) this.a;
        String str = this.b;
        cb3 cb3Var = this.c;
        vz0.a aVarU = ua3Var.u();
        aVarU.getClass();
        im imVar = (im) aVarU;
        imVar.getClass();
        str.getClass();
        imVar.i(str);
        cb3Var.c.getClass();
        imVar.h(System.currentTimeMillis());
        vz0 vz0VarB = imVar.b();
        vz0VarB.getClass();
        return (ua3) vz0VarB;
    }
}
