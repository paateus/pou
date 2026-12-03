package ads_mobile_sdk;

import defpackage.ab4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r71 extends t71 implements lm0 {
    public final /* synthetic */ s71 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r71(s71 s71Var) {
        super(0);
        this.a = s71Var;
    }

    public final Object invoke() {
        defpackage.dm3 dm3Var;
        a81 a81Var = this.a.a;
        if (((Boolean) a81Var.e.getValue()).booleanValue()) {
            Object obj = a81Var.c.get();
            obj.getClass();
            dm3Var = (defpackage.dm3) obj;
        } else {
            Object obj2 = a81Var.b.get();
            obj2.getClass();
            dm3Var = (defpackage.dm3) obj2;
        }
        ab4 ab4Var = this.a.c;
        if (ab4Var != null) {
            dm3Var.a(ab4Var);
        }
        uv uvVar = this.a.b;
        if (uvVar != null) {
            dm3Var.a(uvVar);
        }
        return dm3Var;
    }
}
