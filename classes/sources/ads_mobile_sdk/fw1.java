package ads_mobile_sdk;

import com.google.android.gms.ads.mediation.MediationNativeAdCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fw1 implements MediationNativeAdCallback {
    public final /* synthetic */ hm0 a;

    public fw1(hm0 hm0Var) {
        this.a = hm0Var;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void onAdClosed() {
        this.a.b();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onAdLeftApplication() {
        this.a.a();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void onAdOpened() {
        this.a.c();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoComplete() {
        this.a.f();
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoMute() {
        defpackage.r04 r04VarA = this.a.a();
        if (r04VarA != null) {
            gp3 gp3Var = (gp3) r04VarA;
            o20 o20Var = gp3Var.a;
            cp3 cp3Var = new cp3(gp3Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(cp3Var, null), 2, (Object) null);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPause() {
        defpackage.r04 r04VarA = this.a.a();
        if (r04VarA != null) {
            gp3 gp3Var = (gp3) r04VarA;
            o20 o20Var = gp3Var.a;
            dp3 dp3Var = new dp3(gp3Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(dp3Var, null), 2, (Object) null);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoPlay() {
        defpackage.r04 r04VarA = this.a.a();
        if (r04VarA != null) {
            gp3 gp3Var = (gp3) r04VarA;
            o20 o20Var = gp3Var.a;
            ep3 ep3Var = new ep3(gp3Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(ep3Var, null), 2, (Object) null);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdCallback
    public final void onVideoUnmute() {
        defpackage.r04 r04VarA = this.a.a();
        if (r04VarA != null) {
            gp3 gp3Var = (gp3) r04VarA;
            o20 o20Var = gp3Var.a;
            fp3 fp3Var = new fp3(gp3Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(fp3Var, null), 2, (Object) null);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void reportAdClicked() {
        this.a.d();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdCallback
    public final void reportAdImpression() {
        this.a.e();
    }
}
