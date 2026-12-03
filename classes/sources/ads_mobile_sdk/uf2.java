package ads_mobile_sdk;

import android.view.View;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uf2 extends lt2 implements cn0 {
    public /* synthetic */ defpackage.lv3 a;
    public final /* synthetic */ vf2 b;
    public final /* synthetic */ View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf2(vf2 vf2Var, View view, r10 r10Var) {
        super(3, r10Var);
        this.b = vf2Var;
        this.c = view;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        uf2 uf2Var = new uf2(this.b, this.c, (r10) obj3);
        uf2Var.a = (defpackage.lv3) obj2;
        return uf2Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.b.f.a(this.a, this.c);
        this.b.n.add(this.c);
        return j03.a;
    }
}
