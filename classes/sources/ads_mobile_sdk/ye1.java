package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdInspectorError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ye1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ if1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye1(if1 if1Var, r10 r10Var) {
        super(2, r10Var);
        this.b = if1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ye1(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ye1(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (ads_mobile_sdk.if1.a(r1, r6, (com.google.gson.JsonObject) null, (r10) r5) == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            if1 if1Var = this.b;
            this.a = 1;
            if1Var.getClass();
            obj = if1.b(if1Var, this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        og1 og1Var = (og1) obj;
        if (og1Var.A()) {
            if1 if1Var2 = this.b;
            String strV = og1Var.v();
            this.a = 2;
            AdInspectorError adInspectorError = if1.N;
            if1Var2.getClass();
        }
        return j03.a;
    }
}
