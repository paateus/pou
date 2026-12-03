package ads_mobile_sdk;

import android.view.View;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import defpackage.c34;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u83 extends tc1 implements defpackage.du3 {
    public final RtbAdapter b;
    public View c;
    public c34 d;
    public MediationInterstitialAd e;
    public MediationRewardedAd f;
    public MediationAppOpenAd g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u83(RtbAdapter rtbAdapter) {
        super(rtbAdapter);
        rtbAdapter.getClass();
        this.b = rtbAdapter;
    }
}
