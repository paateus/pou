package ads_mobile_sdk;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class es0 extends lt2 implements bn0 {
    public final /* synthetic */ gs0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es0(gs0 gs0Var, String str, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.a = gs0Var;
        this.b = str;
        this.c = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new es0(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        xz0.f();
        n32.b(obj);
        ls0 ls0Var = this.a.b;
        String str = this.b;
        boolean z = this.c;
        ls0Var.getClass();
        str.getClass();
        try {
            if (ls0Var.e.getValue() != null) {
                Class.forName(ls0Var.d.Q()).getMethod(z ? "beginAdUnitExposure" : "endAdUnitExposure", String.class).invoke(ls0Var.e.getValue(), str);
            }
        } catch (Exception e) {
            ((as3) ls0Var.b).a("FirebaseAnalyticsAdapter.invokeMethod AdUnitExposure", (Throwable) e);
        }
        return j03.a;
    }
}
