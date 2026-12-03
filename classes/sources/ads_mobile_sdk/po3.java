package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class po3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ gp3 b;
    public final /* synthetic */ AdError c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po3(gp3 gp3Var, AdError adError, r10 r10Var) {
        super(2, r10Var);
        this.b = gp3Var;
        this.c = adError;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new po3(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new po3(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            v3 v3Var = this.b.c;
            FullScreenContentError fullScreenContentError = new FullScreenContentError(FullScreenContentError.ErrorCode.e, "Error occurred to show a mediation Ad.", new MediationAdError(this.c.getCode(), this.c.getMessage(), this.c.getDomain()));
            this.a = 1;
            if (v3Var.a(fullScreenContentError, (r10) this) == objF) {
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
