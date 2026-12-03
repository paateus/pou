package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import defpackage.wm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jx2 extends lt2 implements cn0 {
    public int a;
    public /* synthetic */ Throwable b;
    public final /* synthetic */ px2 c;
    public final /* synthetic */ a20 d;
    public final /* synthetic */ wm3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx2(px2 px2Var, a20 a20Var, wm3 wm3Var, r10 r10Var) {
        super(3, r10Var);
        this.c = px2Var;
        this.d = a20Var;
        this.e = wm3Var;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        jx2 jx2Var = new jx2(this.c, this.d, this.e, (r10) obj3);
        jx2Var.b = (Throwable) obj2;
        return jx2Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            Throwable th = this.b;
            px2 px2Var = this.c;
            j01 j01Var = new j01(th, null, null, 6);
            px2Var.getClass();
            LoadAdError loadAdError = new LoadAdError(j01Var.a().d(), defpackage.sp3.a(j01Var), null);
            a20 a20Var = this.d;
            ix2 ix2Var = new ix2(loadAdError, this.e, null);
            this.a = 1;
            if (zn.g(a20Var, ix2Var, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
