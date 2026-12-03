package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import defpackage.wm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ek1 extends wm3 {
    public final AdLoadCallback a;
    public final bn0 b;

    public ek1(AdLoadCallback adLoadCallback, bn0 bn0Var) {
        adLoadCallback.getClass();
        bn0Var.getClass();
        this.a = adLoadCallback;
        this.b = bn0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ck1 ck1Var, r10 r10Var) {
        dk1 dk1Var;
        AdLoadCallback adLoadCallback;
        if (r10Var instanceof dk1) {
            dk1Var = (dk1) r10Var;
            int i = dk1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dk1Var.d = i - Integer.MIN_VALUE;
            } else {
                dk1Var = new dk1(this, r10Var);
            }
        }
        Object obj = dk1Var.b;
        Object objF = xz0.f();
        int i2 = dk1Var.d;
        if (i2 == 0) {
            n32.b(obj);
            AdLoadCallback adLoadCallback2 = this.a;
            bn0 bn0Var = this.b;
            dk1Var.a = adLoadCallback2;
            dk1Var.d = 1;
            Object objInvoke = bn0Var.invoke(ck1Var, dk1Var);
            if (objInvoke == objF) {
                return objF;
            }
            obj = objInvoke;
            adLoadCallback = adLoadCallback2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adLoadCallback = dk1Var.a;
            n32.b(obj);
        }
        adLoadCallback.onAdLoaded(obj);
        return j03.a;
    }

    @Override // defpackage.wm3
    public final void a(LoadAdError loadAdError) {
        loadAdError.getClass();
        this.a.onAdFailedToLoad(loadAdError);
    }

    @Override // defpackage.wm3
    public final void a() {
    }
}
