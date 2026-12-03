package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.ja4;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o23 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ e33 b;
    public final /* synthetic */ CancellationException c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o23(e33 e33Var, CancellationException cancellationException, r10 r10Var) {
        super(2, r10Var);
        this.b = e33Var;
        this.c = cancellationException;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new o23(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new o23(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            wy2 wy2Var = this.b.d;
            if (wy2Var == null) {
                vz0.l("adLoader");
                wy2Var = null;
            }
            j01 j01Var = new j01(this.c, kk1.k, null, 4);
            this.a = 1;
            if (wy2Var.a((ja4) j01Var, (ResponseInfo) null, (r10) this) == objF) {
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
