package com.unity3d.ads.core.domain.capability;

import com.unity3d.ads.core.domain.IsCronetFallbackAvailable;
import defpackage.d50;
import defpackage.nm0;
import defpackage.nn0;
import defpackage.tv;
import defpackage.uv;
import defpackage.xx2;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ClassPresenceCapabilitiesChecker implements CapabilitiesChecker {
    public static final Companion Companion = new Companion(null);
    private static final List<lo1> PROBES = tv.o(xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_CRONET, "org.chromium.net.CronetEngine"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_CRONET_FALLBACK_PROVIDER, IsCronetFallbackAvailable.FALLBACK_PROVIDER_CLASS), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_OKHTTP3, "okhttp3.OkHttpClient"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_PLAY_SERVICES_BASE, "com.google.android.gms.common.GoogleApiAvailability"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_OMID, "com.iab.omid.library.unity3d.Omid"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_INSTALL_REFERRER, "com.android.installreferrer.api.InstallReferrerClient"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_APP_SET_ID, "com.google.android.gms.appset.AppSet"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_FIREBASE_INSTALLATIONS, "com.google.firebase.installations.FirebaseInstallations"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_BILLING_CLIENT, "com.android.billingclient.api.BillingClient"), xx2.a(InitializationRequestOuterClass.QuickCapabilities.Android.Capability.CAPABILITY_AD_QUALITY, "com.ironsource.adqualitysdk.sdk.IronSourceAdQuality"));
    private final nm0 isClassPresent;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.core.domain.capability.ClassPresenceCapabilitiesChecker$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends nn0 implements nm0 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, CapabilitiesCheckerKt.class, "isClassResolvable", "isClassResolvable(Ljava/lang/String;)Z", 1);
        }

        @Override // defpackage.nm0
        public final Boolean invoke(String str) {
            str.getClass();
            return Boolean.valueOf(CapabilitiesCheckerKt.isClassResolvable(str));
        }
    }

    public /* synthetic */ ClassPresenceCapabilitiesChecker(nm0 nm0Var, int i, d50 d50Var) {
        this((i & 1) != 0 ? AnonymousClass1.INSTANCE : nm0Var);
    }

    @Override // com.unity3d.ads.core.domain.capability.CapabilitiesChecker
    public List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> invoke() {
        List<lo1> list = PROBES;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Boolean) this.isClassPresent.invoke((String) ((lo1) obj).b())).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(uv.w(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add((InitializationRequestOuterClass.QuickCapabilities.Android.Capability) ((lo1) obj2).c());
        }
        return arrayList2;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final List<lo1> getPROBES() {
            return ClassPresenceCapabilitiesChecker.PROBES;
        }

        private Companion() {
        }
    }

    public ClassPresenceCapabilitiesChecker(nm0 nm0Var) {
        nm0Var.getClass();
        this.isClassPresent = nm0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClassPresenceCapabilitiesChecker() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
