package ads_mobile_sdk;

import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pf2 extends lt2 implements cn0 {
    public /* synthetic */ defpackage.lv3 a;
    public final /* synthetic */ vf2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf2(vf2 vf2Var, r10 r10Var) {
        super(3, r10Var);
        this.b = vf2Var;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        pf2 pf2Var = new pf2(this.b, (r10) obj3);
        pf2Var.a = (defpackage.lv3) obj2;
        return pf2Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        defpackage.lv3 lv3Var = this.a;
        List list = this.b.n;
        list.getClass();
        yv.L(list);
        List list2 = this.b.n;
        list2.getClass();
        View view = (View) bw.f0(list2);
        if (view != null) {
            this.b.f.a(lv3Var, view);
        }
        return j03.a;
    }
}
