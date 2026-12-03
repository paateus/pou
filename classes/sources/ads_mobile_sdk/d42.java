package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.gson.JsonObject;
import defpackage.c34;
import defpackage.k54;
import defpackage.rb4;
import defpackage.s34;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d42 implements y54 {
    public final BaseRequest a;
    public final NativeRequest b;
    public final l43 c;
    public final Context d;
    public final f0 e;
    public final hm0 f;
    public final defpackage.kj3 g;

    public d42(BaseRequest baseRequest, NativeRequest nativeRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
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

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // defpackage.y54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ec3 ec3Var, i2 i2Var, defpackage.du3 du3Var, do3 do3Var) {
        NativeRequest nativeRequest;
        RequestConfiguration requestConfiguration;
        JsonObject jsonObject;
        qv1 qv1Var = (qv1) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        do3Var.getClass();
        Context contextG = this.e.g();
        if (contextG == null) {
            contextG = this.d;
        }
        Context context = contextG;
        BaseRequest baseRequest = this.a;
        NativeRequest nativeRequest2 = this.b;
        RequestConfiguration requestConfigurationA = this.c.a();
        JsonObject jsonObject2 = i2Var.c;
        hm0 hm0Var = this.f;
        qv1Var.getClass();
        context.getClass();
        baseRequest.getClass();
        nativeRequest2.getClass();
        requestConfigurationA.getClass();
        jsonObject2.getClass();
        do3Var.getClass();
        hm0Var.getClass();
        try {
            Adapter adapter = qv1Var.a;
            try {
                try {
                    nativeRequest = nativeRequest2;
                    try {
                        jsonObject = jsonObject2;
                        try {
                            requestConfiguration = requestConfigurationA;
                            try {
                                MediationNativeAdConfiguration mediationNativeAdConfiguration = new MediationNativeAdConfiguration(context, com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.b(jsonObject2), defpackage.ir3.a(baseRequest, qv1Var.a), requestConfigurationA.j(context), null, requestConfigurationA.g().d(), requestConfigurationA.h().d(), defpackage.ir3.d(jsonObject2, requestConfigurationA), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.c(nativeRequest));
                                mv1 mv1Var = new mv1(qv1Var);
                                do3Var.getClass();
                                hm0Var.getClass();
                                hm0Var = hm0Var;
                                try {
                                    adapter.loadNativeAdMapper(mediationNativeAdConfiguration, new cw1(hm0Var, do3Var, mv1Var));
                                } catch (IllegalStateException e) {
                                    e = e;
                                    if (!as2.A(e.getMessage(), Adapter.ERROR_MESSAGE_METHOD_NOT_FOUND, false, 2, (Object) null)) {
                                    }
                                }
                            } catch (IllegalStateException e2) {
                                e = e2;
                                hm0Var = hm0Var;
                                if (!as2.A(e.getMessage(), Adapter.ERROR_MESSAGE_METHOD_NOT_FOUND, false, 2, (Object) null)) {
                                }
                            }
                        } catch (IllegalStateException e3) {
                            e = e3;
                            requestConfiguration = requestConfigurationA;
                        }
                    } catch (IllegalStateException e4) {
                        e = e4;
                        requestConfiguration = requestConfigurationA;
                        jsonObject = jsonObject2;
                        if (!as2.A(e.getMessage(), Adapter.ERROR_MESSAGE_METHOD_NOT_FOUND, false, 2, (Object) null)) {
                            throw e;
                        }
                        Adapter adapter2 = qv1Var.a;
                        RequestConfiguration requestConfiguration2 = requestConfiguration;
                        hm0 hm0Var2 = hm0Var;
                        MediationNativeAdConfiguration mediationNativeAdConfiguration2 = new MediationNativeAdConfiguration(context, com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.b(jsonObject), defpackage.ir3.a(baseRequest, qv1Var.a), requestConfiguration2.j(context), null, requestConfiguration2.g().d(), requestConfiguration2.h().d(), defpackage.ir3.d(jsonObject, requestConfiguration2), com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, defpackage.ir3.c(nativeRequest));
                        nv1 nv1Var = new nv1(qv1Var);
                        do3Var.getClass();
                        hm0Var2.getClass();
                        adapter2.loadNativeAd(mediationNativeAdConfiguration2, new gw1(hm0Var2, do3Var, nv1Var));
                    }
                } catch (IllegalStateException e5) {
                    e = e5;
                    requestConfiguration = requestConfigurationA;
                    jsonObject = jsonObject2;
                    nativeRequest = nativeRequest2;
                }
            } catch (IllegalStateException e6) {
                e = e6;
                requestConfiguration = requestConfigurationA;
                jsonObject = jsonObject2;
                nativeRequest = nativeRequest2;
            }
        } catch (IllegalStateException e7) {
            e = e7;
            nativeRequest = nativeRequest2;
        }
    }

    @Override // defpackage.y54
    public final rb4 a(ec3 ec3Var, i2 i2Var, Object obj) {
        qv1 qv1Var = (qv1) obj;
        ec3Var.getClass();
        i2Var.getClass();
        qv1Var.getClass();
        s34 s34Var = (s34) this.g.get();
        c34 c34Var = qv1Var.c;
        c34 c34Var2 = null;
        if (c34Var == null) {
            vz0.l("nativeAdMapper");
            c34Var = null;
        }
        ij0 ij0Var = (ij0) s34Var;
        ij0Var.getClass();
        c34Var.getClass();
        ij0Var.p = c34Var;
        c34 c34Var3 = qv1Var.c;
        if (c34Var3 != null) {
            c34Var2 = c34Var3;
        } else {
            vz0.l("nativeAdMapper");
        }
        ij0Var.q = k54.a(c34Var2, this.b.i());
        return ij0Var;
    }
}
