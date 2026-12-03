package ads_mobile_sdk;

import androidx.activity.ComponentActivity;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fy0 extends lt2 implements bn0 {
    public final /* synthetic */ ComponentActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0(ComponentActivity componentActivity, r10 r10Var) {
        super(2, r10Var);
        this.a = componentActivity;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new fy0(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new fy0(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        this.a.finish();
        return j03.a;
    }
}
