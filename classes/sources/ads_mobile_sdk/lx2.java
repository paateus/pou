package ads_mobile_sdk;

import defpackage.wm3;
import defpackage.y74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lx2 extends lt2 implements bn0 {
    public final /* synthetic */ wm3 a;
    public final /* synthetic */ y74 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx2(wm3 wm3Var, y74 y74Var, r10 r10Var) {
        super(2, r10Var);
        this.a = wm3Var;
        this.b = y74Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new lx2(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new lx2(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new kx2(this.a, this.b, null), 3, (Object) null);
        return j03.a;
    }
}
