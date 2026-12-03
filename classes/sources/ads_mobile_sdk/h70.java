package ads_mobile_sdk;

import org.chromium.net.CronetEngine;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h70 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ k70 c;
    public final /* synthetic */ f81 d;
    public final /* synthetic */ CronetEngine e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h70(long j, k70 k70Var, f81 f81Var, CronetEngine cronetEngine, boolean z, boolean z2, r10 r10Var) {
        super(2, r10Var);
        this.b = j;
        this.c = k70Var;
        this.d = f81Var;
        this.e = cronetEngine;
        this.f = z;
        this.g = z2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new h70(this.b, this.c, this.d, this.e, this.f, this.g, r10Var);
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
        long j = this.b;
        g70 g70Var = new g70(this.c, this.d, this.e, this.f, this.g, null);
        this.a = 1;
        Object objC = fw2.c(j, g70Var, this);
        return objC == objF ? objF : objC;
    }
}
