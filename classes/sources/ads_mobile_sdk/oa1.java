package ads_mobile_sdk;

import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oa1 implements defpackage.ex3 {
    public final /* synthetic */ f0 a;
    public final /* synthetic */ Set b;

    public oa1(f0 f0Var, Set set) {
        this.a = f0Var;
        this.b = set;
    }

    @Override // defpackage.ex3
    public final j03 a() {
        f0 f0Var = this.a;
        Set set = this.b;
        f0Var.getClass();
        set.getClass();
        synchronized (f0Var) {
            f0Var.h.addAll(set);
        }
        return j03.a;
    }
}
