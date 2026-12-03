package ads_mobile_sdk;

import defpackage.me3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ic0 extends lt2 implements bn0 {
    public final /* synthetic */ r31 a;
    public final /* synthetic */ boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic0(r31 r31Var, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.a = r31Var;
        this.b = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ic0(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ic0(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        me3 me3Var = this.a.p;
        if (me3Var != null) {
            yy0 yy0Var = (yy0) me3Var;
            if ((!this.b || yy0Var.h()) && !yy0Var.f()) {
                dy dyVar = yy0Var.s;
                if (dyVar != null) {
                    dyVar.setVisibility(0);
                }
                yy0Var.u = false;
            } else {
                dy dyVar2 = yy0Var.s;
                if (dyVar2 != null) {
                    dyVar2.setVisibility(8);
                }
                yy0Var.u = true;
            }
        }
        return j03.a;
    }
}
