package ads_mobile_sdk;

import org.chromium.net.CronetEngine;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g70 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ k70 b;
    public final /* synthetic */ f81 c;
    public final /* synthetic */ CronetEngine d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g70(k70 k70Var, f81 f81Var, CronetEngine cronetEngine, boolean z, boolean z2, r10 r10Var) {
        super(2, r10Var);
        this.b = k70Var;
        this.c = f81Var;
        this.d = cronetEngine;
        this.e = z;
        this.f = z2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new g70(this.b, this.c, this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        k70 k70Var = this.b;
        f81 f81Var = this.c;
        CronetEngine cronetEngine = this.d;
        boolean z = this.e;
        boolean z2 = this.f;
        this.a = 1;
        Object objA = k70Var.a(f81Var, cronetEngine, z, z2, (r10) this);
        return objA == objF ? objF : objA;
    }
}
