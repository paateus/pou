package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.wm3;
import defpackage.x44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qy2 extends lt2 implements bn0 {
    public final /* synthetic */ wy2 a;
    public final /* synthetic */ ja4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy2(wy2 wy2Var, ja4 ja4Var, r10 r10Var) {
        super(2, r10Var);
        this.a = wy2Var;
        this.b = ja4Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new qy2(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new qy2(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        wy2 wy2Var = this.a;
        wm3 wm3Var = wy2Var.y;
        if (wm3Var != null) {
            defpackage.wx3 wx3Var = o21.f;
            ja4 ja4Var = this.b;
            rk1 rk1Var = rk1.b;
            a20 a20VarPlus = rk1Var.plus(getContext());
            x44 x44Var = rs3.b;
            a20 a20VarMinusKey = a20VarPlus.minusKey(x44Var);
            b bVar = i20.Ro;
            a20 a20VarMinusKey2 = a20VarMinusKey.minusKey(bVar);
            b bVar2 = b21.So;
            zn.d(p20.a(a20VarMinusKey2.minusKey(bVar2)), (a20) null, (s20) null, new ny2(null, wm3Var, ja4Var), 3, (Object) null);
            zn.d(p20.a(rk1Var.plus(getContext()).minusKey(x44Var).minusKey(bVar).minusKey(bVar2)), (a20) null, (s20) null, new oy2(wm3Var, null), 3, (Object) null);
            this.a.y = null;
        } else {
            defpackage.wx3 wx3Var2 = o21.f;
            zn.d(p20.a(rk1.b.plus(getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new py2(wy2Var, null), 3, (Object) null);
        }
        return j03.a;
    }
}
