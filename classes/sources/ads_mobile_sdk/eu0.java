package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eu0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ju0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu0(ju0 ju0Var, r10 r10Var) {
        super(2, r10Var);
        this.b = ju0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new eu0(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new eu0(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ju0 ju0Var = this.b;
            FullScreenContentError fullScreenContentError = new FullScreenContentError(FullScreenContentError.ErrorCode.d, "Fullscreen ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies", null);
            this.a = 1;
            if (ju0Var.a(fullScreenContentError, (r10) this) == objF) {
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
