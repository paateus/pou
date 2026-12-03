package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yz0 extends lt2 implements bn0 {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz0(Context context, r10 r10Var) {
        super(2, r10Var);
        this.a = context;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new yz0(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new yz0(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        zz0 zz0Var = zz0.a;
        zz0.a(this.a);
        return j03.a;
    }
}
