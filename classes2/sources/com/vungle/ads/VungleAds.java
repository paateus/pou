package com.vungle.ads;

import android.app.Application;
import android.content.Context;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.t2;
import com.vungle.ads.internal.w2;
import defpackage.d50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class VungleAds {
    public static final String TAG = "VungleAds";
    public static final Companion Companion = new Companion(null);
    public static w2 a = new w2();
    public static t2 b = new t2();
    public static final FirstPartyData firstPartyData = new FirstPartyData();

    public static final void deInit(Context context) {
        Companion.deInit(context);
    }

    public static final void getBiddingToken(Context context, BidTokenCallback bidTokenCallback) {
        Companion.getBiddingToken(context, bidTokenCallback);
    }

    public static final String getSdkVersion() {
        return Companion.getSdkVersion();
    }

    public static final void init(Context context, String str, InitializationListener initializationListener) throws Throwable {
        Companion.init(context, str, initializationListener);
    }

    public static final boolean isInitialized() {
        return Companion.isInitialized();
    }

    public static final boolean isInline(String str) {
        return Companion.isInline(str);
    }

    public static final void setIntegrationName(String str, String str2) {
        Companion.setIntegrationName(str, str2);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final void deInit(Context context) {
            context.getClass();
            VungleAds.b.a();
        }

        public final void getBiddingToken(Context context, BidTokenCallback bidTokenCallback) {
            context.getClass();
            bidTokenCallback.getClass();
            VungleAds.a.getClass();
            w2.a(context, bidTokenCallback);
        }

        public final String getSdkVersion() {
            VungleAds.a.getClass();
            return BuildConfig.VERSION_NAME;
        }

        public final void init(Context context, String str, InitializationListener initializationListener) throws Throwable {
            context.getClass();
            str.getClass();
            initializationListener.getClass();
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            t2 t2Var = VungleAds.b;
            context.getClass();
            t2Var.a(context, str, initializationListener);
        }

        public final boolean isInitialized() {
            return VungleAds.b.a.get();
        }

        public final boolean isInline(String str) {
            str.getClass();
            ConfigManager.INSTANCE.getClass();
            j3 j3VarA = ConfigManager.a(str);
            if (j3VarA != null) {
                return j3VarA.f();
            }
            return false;
        }

        public final void setIntegrationName(String str, String str2) {
            str.getClass();
            str2.getClass();
            VungleAds.b.a(str, str2);
        }

        public Companion() {
        }
    }
}
