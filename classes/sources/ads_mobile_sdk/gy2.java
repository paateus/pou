package ads_mobile_sdk;

import android.view.ViewGroup;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gy2 extends lt2 implements bn0 {
    public final /* synthetic */ wy2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy2(wy2 wy2Var, r10 r10Var) {
        super(2, r10Var);
        this.a = wy2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new gy2(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new gy2(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        wy2 wy2Var = this.a;
        wy2Var.z = wy2Var.a(this.a.n, wy2Var.t.getAdSize());
        wy2 wy2Var2 = this.a;
        ViewGroup viewGroup = wy2Var2.B;
        if (viewGroup != null) {
            o53 o53Var = wy2Var2.z;
            if (o53Var == null) {
                vz0.l("_adFrame");
                o53Var = null;
            }
            viewGroup.addView(o53Var);
        }
        this.a.B = null;
        return j03.a;
    }
}
