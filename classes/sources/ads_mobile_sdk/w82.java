package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.c34;
import defpackage.k54;
import defpackage.rb4;
import defpackage.s34;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w82 implements y54 {
    public final BaseRequest a;
    public final NativeRequest b;
    public final l43 c;
    public final Context d;
    public final f0 e;
    public final hm0 f;
    public final defpackage.kj3 g;

    public w82(BaseRequest baseRequest, NativeRequest nativeRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
        baseRequest.getClass();
        nativeRequest.getClass();
        l43Var.getClass();
        context.getClass();
        f0Var.getClass();
        hm0Var.getClass();
        vl3Var.getClass();
        this.a = baseRequest;
        this.b = nativeRequest;
        this.c = l43Var;
        this.d = context;
        this.e = f0Var;
        this.f = hm0Var;
        this.g = vl3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // defpackage.y54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ec3 ec3Var, i2 i2Var, defpackage.du3 du3Var, do3 do3Var) {
        NativeRequest nativeRequest;
        RequestConfiguration requestConfiguration;
        hm0 hm0Var;
        u83 u83Var = (u83) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        u83Var.getClass();
        do3Var.getClass();
        Context contextG = this.e.g();
        if (contextG == null) {
            contextG = this.d;
        }
        Context context = contextG;
        BaseRequest baseRequest = this.a;
        NativeRequest nativeRequest2 = this.b;
        RequestConfiguration requestConfigurationA = this.c.a();
        hm0 hm0Var2 = this.f;
        u83Var.getClass();
        context.getClass();
        baseRequest.getClass();
        nativeRequest2.getClass();
        requestConfigurationA.getClass();
        i2Var.getClass();
        do3Var.getClass();
        hm0Var2.getClass();
        try {
            RtbAdapter rtbAdapter = u83Var.b;
            try {
                try {
                    requestConfiguration = requestConfigurationA;
                    nativeRequest = nativeRequest2;
                    try {
                        MediationNativeAdConfiguration mediationNativeAdConfiguration = new MediationNativeAdConfiguration(context, i2Var.r, defpackage.ir3.b(i2Var.c), defpackage.ir3.a(baseRequest, u83Var.a), requestConfigurationA.j(context), null, requestConfigurationA.g().d(), requestConfigurationA.h().d(), defpackage.ir3.d(i2Var.c, requestConfigurationA), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.c(nativeRequest2));
                        q83 q83Var = new q83(u83Var);
                        do3Var.getClass();
                        hm0Var2.getClass();
                        hm0Var = hm0Var2;
                        try {
                            rtbAdapter.loadRtbNativeAdMapper(mediationNativeAdConfiguration, new cw1(hm0Var, do3Var, q83Var));
                        } catch (IllegalStateException e) {
                            e = e;
                            if (as2.A(e.getMessage(), Adapter.ERROR_MESSAGE_METHOD_NOT_FOUND, false, 2, (Object) null)) {
                            }
                        }
                    } catch (IllegalStateException e2) {
                        e = e2;
                        hm0Var = hm0Var2;
                    }
                } catch (IllegalStateException e3) {
                    e = e3;
                    requestConfiguration = requestConfigurationA;
                    nativeRequest = nativeRequest2;
                    hm0Var = hm0Var2;
                    if (as2.A(e.getMessage(), Adapter.ERROR_MESSAGE_METHOD_NOT_FOUND, false, 2, (Object) null)) {
                        throw e;
                    }
                    RtbAdapter rtbAdapter2 = u83Var.b;
                    RequestConfiguration requestConfiguration2 = requestConfiguration;
                    hm0 hm0Var3 = hm0Var;
                    MediationNativeAdConfiguration mediationNativeAdConfiguration2 = new MediationNativeAdConfiguration(context, i2Var.r, defpackage.ir3.b(i2Var.c), defpackage.ir3.a(baseRequest, u83Var.a), requestConfiguration2.j(context), null, requestConfiguration2.g().d(), requestConfiguration2.h().d(), defpackage.ir3.d(i2Var.c, requestConfiguration2), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.c(nativeRequest));
                    r83 r83Var = new r83(u83Var);
                    do3Var.getClass();
                    hm0Var3.getClass();
                    rtbAdapter2.loadRtbNativeAd(mediationNativeAdConfiguration2, new gw1(hm0Var3, do3Var, r83Var));
                }
            } catch (IllegalStateException e4) {
                e = e4;
                requestConfiguration = requestConfigurationA;
            }
        } catch (IllegalStateException e5) {
            e = e5;
            nativeRequest = nativeRequest2;
            requestConfiguration = requestConfigurationA;
        }
    }

    @Override // defpackage.y54
    public final rb4 a(ec3 ec3Var, i2 i2Var, Object obj) {
        u83 u83Var = (u83) obj;
        ec3Var.getClass();
        i2Var.getClass();
        u83Var.getClass();
        s34 s34Var = (s34) this.g.get();
        c34 c34Var = u83Var.d;
        c34 c34Var2 = null;
        if (c34Var == null) {
            vz0.l("nativeAdMapper");
            c34Var = null;
        }
        ij0 ij0Var = (ij0) s34Var;
        ij0Var.getClass();
        c34Var.getClass();
        ij0Var.p = c34Var;
        c34 c34Var3 = u83Var.d;
        if (c34Var3 != null) {
            c34Var2 = c34Var3;
        } else {
            vz0.l("nativeAdMapper");
        }
        ij0Var.q = k54.a(c34Var2, this.b.i());
        return ij0Var;
    }
}
