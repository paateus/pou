package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import defpackage.bg4;
import defpackage.wm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qk1 extends wm3 {
    public final AdLoadCallback a;
    public final nm0 b;

    public qk1(AdLoadCallback adLoadCallback, nm0 nm0Var) {
        adLoadCallback.getClass();
        nm0Var.getClass();
        this.a = adLoadCallback;
        this.b = nm0Var;
    }

    @Override // defpackage.wm3
    public final Object a(bg4 bg4Var, r10 r10Var) {
        this.a.onAdLoaded(this.b.invoke((defpackage.n34) bg4Var));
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
