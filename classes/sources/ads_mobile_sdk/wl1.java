package ads_mobile_sdk;

import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wl1 extends lt2 implements bn0 {
    public final /* synthetic */ cm1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl1(cm1 cm1Var, r10 r10Var) {
        super(2, r10Var);
        this.a = cm1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new wl1(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new wl1(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        xz0.f();
        n32.b(obj);
        this.a.a();
        return j03.a;
    }
}
