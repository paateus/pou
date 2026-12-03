package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cx2 extends lt2 implements cn0 {
    public int a;
    public /* synthetic */ nh0 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ px2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx2(px2 px2Var, r10 r10Var) {
        super(3, r10Var);
        this.d = px2Var;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        cx2 cx2Var = new cx2(this.d, (r10) obj3);
        cx2Var.b = (nh0) obj;
        cx2Var.c = (Throwable) obj2;
        return cx2Var.invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        if (r3.emit(r1, r7) == r0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        nh0 nh0Var;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            nh0 nh0Var2 = this.b;
            th = this.c;
            f01.b("Ad failed to load", th);
            px2 px2Var = this.d;
            this.b = nh0Var2;
            this.c = th;
            this.a = 1;
            if (px2Var.c(this) != objF) {
                nh0Var = nh0Var2;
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
        th = this.c;
        nh0Var = this.b;
        n32.b(obj);
        px2 px2Var2 = this.d;
        j01 j01Var = new j01(th, null, null, 6);
        px2Var2.getClass();
        qx2 qx2Var = new qx2(new LoadAdError(j01Var.a().d(), defpackage.sp3.a(j01Var), null));
        this.b = null;
        this.c = null;
        this.a = 2;
    }
}
