package ads_mobile_sdk;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class og2 extends lt2 implements bn0 {
    public final /* synthetic */ ViewParent a;
    public final /* synthetic */ pg2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og2(ViewParent viewParent, pg2 pg2Var, r10 r10Var) {
        super(2, r10Var);
        this.a = viewParent;
        this.b = pg2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new og2(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new og2(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ((ViewGroup) this.a).removeView(this.b.g());
        Context contextG = this.b.P.g();
        if (contextG == null) {
            contextG = this.b.a;
        }
        return fn.a(this.b.a(contextG));
    }
}
