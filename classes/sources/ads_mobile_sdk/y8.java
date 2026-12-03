package ads_mobile_sdk;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AgeRestrictedTreatment;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import defpackage.cn1;
import defpackage.d94;
import defpackage.z54;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y8 implements z54 {
    public final d94 a;
    public final BaseRequest b;
    public final Optional c;
    public final l43 d;
    public final Context e;
    public final j53 f;
    public final boolean g;
    public final ex0 h;
    public final long i;
    public final boolean j;
    public final Optional k;

    public y8(d94 d94Var, BaseRequest baseRequest, Optional optional, l43 l43Var, Context context, j53 j53Var, boolean z, ex0 ex0Var, long j, boolean z2, Optional optional2) {
        d94Var.getClass();
        baseRequest.getClass();
        optional.getClass();
        l43Var.getClass();
        context.getClass();
        j53Var.getClass();
        ex0Var.getClass();
        optional2.getClass();
        this.a = d94Var;
        this.b = baseRequest;
        this.c = optional;
        this.d = l43Var;
        this.e = context;
        this.f = j53Var;
        this.g = z;
        this.h = ex0Var;
        this.i = j;
        this.j = z2;
        this.k = optional2;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_REQUEST;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        RequestConfiguration requestConfigurationA = this.d.a();
        defpackage.wx3 wx3Var = o21.f;
        boolean zJ = (defpackage.mu3.a() && this.b.w().getBoolean("_emulatorLiveAds", false)) ? false : requestConfigurationA.j(this.e);
        this.a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BaseRequest baseRequest = this.b;
        RequestConfiguration.TagForChildDirectedTreatment tagForChildDirectedTreatmentG = requestConfigurationA.g();
        RequestConfiguration.TagForUnderAgeOfConsent tagForUnderAgeOfConsentH = requestConfigurationA.h();
        AgeRestrictedTreatment ageRestrictedTreatmentD = requestConfigurationA.d();
        RequestConfiguration.MaxAdContentRating maxAdContentRatingE = requestConfigurationA.e();
        j53 j53Var = this.f;
        int iE = requestConfigurationA.f().e();
        BannerRequest bannerRequest = (BannerRequest) cn1.b(this.c);
        boolean zP = bannerRequest != null ? bannerRequest.p() : false;
        boolean z = this.g;
        ex0 ex0Var = this.h;
        long j = jElapsedRealtime - this.i;
        boolean z2 = this.j;
        Boolean bool = (Boolean) cn1.b(this.k);
        return new q01(new x8(baseRequest, jElapsedRealtime, tagForChildDirectedTreatmentG, tagForUnderAgeOfConsentH, ageRestrictedTreatmentD, maxAdContentRatingE, zJ, j53Var, iE, zP, z, ex0Var, j, z2, bool != null ? bool.booleanValue() : false));
    }
}
