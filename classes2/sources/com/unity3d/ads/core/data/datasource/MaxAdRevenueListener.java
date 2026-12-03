package com.unity3d.ads.core.data.datasource;

import android.os.Bundle;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.ads.core.data.model.AdRevenueAdFormat;
import com.unity3d.ads.core.data.model.AdRevenueData;
import com.unity3d.ads.core.data.model.AdRevenueOrigin;
import com.unity3d.ads.core.domain.events.HandleAdRevenueEvent;
import com.unity3d.ads.core.log.Logger;
import defpackage.bn0;
import defpackage.bo;
import defpackage.bw;
import defpackage.d50;
import defpackage.es2;
import defpackage.hs2;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import gatewayprotocol.v1.ClientInfoOuterClass;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MaxAdRevenueListener {
    public static final Companion Companion = new Companion(null);
    private static final String KEY_AD_FORMAT = "ad_format";
    private static final String KEY_COUNTRY_CODE = "country_code";
    private static final String KEY_MAX_AD_UNIT_ID = "max_ad_unit_id";
    private static final String KEY_NETWORK_NAME = "network_name";
    private static final String KEY_REVENUE = "revenue";
    private static final String KEY_THIRD_PARTY_AD_PLACEMENT_ID = "third_party_ad_placement_id";
    private static final int MAX_STRING_LENGTH = 500;
    private final HandleAdRevenueEvent handleAdRevenueEvent;
    private final Logger logger;
    private final o20 scope;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.MaxAdRevenueListener$onMessageReceived$2", f = "MaxAdRevenueListener.kt", l = {45}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.data.datasource.MaxAdRevenueListener$onMessageReceived$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        final /* synthetic */ Bundle $messageData;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Bundle bundle, r10 r10Var) {
            super(2, r10Var);
            this.$messageData = bundle;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return MaxAdRevenueListener.this.new AnonymousClass2(this.$messageData, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            AdRevenueData adRevenueData;
            Object objF = xz0.f();
            int i = this.label;
            try {
            } catch (Exception e) {
                MaxAdRevenueListener.this.logger.trace("Failed to process ad revenue event", e);
            }
            if (i == 0) {
                n32.b(obj);
                AdRevenueData revenueBundle = MaxAdRevenueListener.this.parseRevenueBundle(this.$messageData);
                MaxAdRevenueListener maxAdRevenueListener = MaxAdRevenueListener.this;
                if (revenueBundle == null) {
                    Logger.DefaultImpls.trace$default(maxAdRevenueListener.logger, "Failed to parse revenue event", null, 2, null);
                    return j03.a;
                }
                HandleAdRevenueEvent handleAdRevenueEvent = maxAdRevenueListener.handleAdRevenueEvent;
                ClientInfoOuterClass.MediationProvider mediationProvider = ClientInfoOuterClass.MediationProvider.MEDIATION_PROVIDER_MAX;
                AdRevenueOrigin adRevenueOrigin = AdRevenueOrigin.AUTOMATIC_COLLECTION;
                this.L$0 = revenueBundle;
                this.label = 1;
                if (handleAdRevenueEvent.invoke(revenueBundle, mediationProvider, adRevenueOrigin, this) == objF) {
                    return objF;
                }
                adRevenueData = revenueBundle;
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                adRevenueData = (AdRevenueData) this.L$0;
                n32.b(obj);
            }
            Logger.DefaultImpls.trace$default(MaxAdRevenueListener.this.logger, "Ad revenue event sent: revenue=" + adRevenueData.getRevenue() + ", network=" + adRevenueData.getNetworkName(), null, 2, null);
            return j03.a;
        }
    }

    public MaxAdRevenueListener(HandleAdRevenueEvent handleAdRevenueEvent, o20 o20Var, Logger logger) {
        handleAdRevenueEvent.getClass();
        o20Var.getClass();
        logger.getClass();
        this.handleAdRevenueEvent = handleAdRevenueEvent;
        this.scope = o20Var;
        this.logger = logger;
    }

    public static CharSequence a(Bundle bundle, String str) {
        String string;
        StringBuilder sb;
        try {
            Object obj = bundle.get(str);
            if (obj == null) {
                string = "null";
            } else if (obj instanceof String) {
                if (((String) obj).length() <= 500) {
                    sb = new StringBuilder("\"");
                    sb.append((String) obj);
                    sb.append('\"');
                } else {
                    sb = new StringBuilder("\"");
                    sb.append(hs2.f1((String) obj, 500));
                    sb.append("...\"");
                }
                string = sb.toString();
            } else {
                string = obj.toString();
            }
            return str + '=' + string;
        } catch (Throwable unused) {
            return str + "=<error>";
        }
    }

    public static String b(MaxAdRevenueListener maxAdRevenueListener, Bundle bundle) {
        return "Ad revenue subscribed event (raw): " + maxAdRevenueListener.bundleToTraceString(bundle);
    }

    private final String bundleToTraceString(final Bundle bundle) {
        try {
            if (bundle.isEmpty()) {
                return "{}";
            }
            Set<String> setKeySet = bundle.keySet();
            setKeySet.getClass();
            return bw.c0(setKeySet, null, "{", "}", 0, null, new nm0() { // from class: id1
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return MaxAdRevenueListener.a(bundle, (String) obj);
                }
            }, 25, null);
        } catch (Throwable unused) {
            return "<error serializing bundle>";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r1.equals("REWARDED_INTERSTITIAL") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r1.equals("REWARDED_INTER") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        if (r1.equals("REWARDED") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.REWARDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        if (r1.equals("INTER") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0060, code lost:
    
        if (r1.equals("INTERSTITIAL") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0065, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.INTERSTITIAL;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AdRevenueAdFormat parseMaxAdFormatString(String str) {
        if (str == null || es2.f0(str)) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        switch (upperCase.hashCode()) {
            case -1999289321:
                if (upperCase.equals("NATIVE")) {
                    return AdRevenueAdFormat.NATIVE;
                }
                return AdRevenueAdFormat.Companion.fromString(str);
            case -1372958932:
                break;
            case 2374915:
                if (upperCase.equals("MREC")) {
                    return AdRevenueAdFormat.MREC;
                }
                return AdRevenueAdFormat.Companion.fromString(str);
            case 69823676:
                break;
            case 543046670:
                break;
            case 1654540619:
                break;
            case 1854800829:
                break;
            case 1951953708:
                if (upperCase.equals("BANNER")) {
                    return AdRevenueAdFormat.BANNER;
                }
                return AdRevenueAdFormat.Companion.fromString(str);
            default:
                return AdRevenueAdFormat.Companion.fromString(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:15:0x004b, B:17:0x0053, B:19:0x005a, B:21:0x0062, B:23:0x0069, B:25:0x0071, B:27:0x0078, B:29:0x0080, B:31:0x0087, B:9:0x001c, B:11:0x0026, B:13:0x0033, B:14:0x0039), top: B:35:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AdRevenueData parseRevenueBundle(Bundle bundle) {
        Double dValueOf;
        try {
            if (bundle.containsKey(KEY_REVENUE)) {
                double d = bundle.getDouble(KEY_REVENUE);
                if (d >= 0.0d && Math.abs(d) <= Double.MAX_VALUE) {
                    dValueOf = Double.valueOf(d);
                    String string = bundle.getString(KEY_COUNTRY_CODE);
                    String strValidateString = string == null ? validateString(string) : null;
                    String string2 = bundle.getString(KEY_NETWORK_NAME);
                    String strValidateString2 = string2 == null ? validateString(string2) : null;
                    String string3 = bundle.getString(KEY_MAX_AD_UNIT_ID);
                    String strValidateString3 = string3 == null ? validateString(string3) : null;
                    String string4 = bundle.getString(KEY_THIRD_PARTY_AD_PLACEMENT_ID);
                    return new AdRevenueData(null, dValueOf, strValidateString, strValidateString2, strValidateString3, string4 == null ? validateString(string4) : null, parseMaxAdFormatString(bundle.getString(KEY_AD_FORMAT)), 1, null);
                }
                Logger.DefaultImpls.trace$default(this.logger, "Invalid or missing revenue in revenue event: " + d, null, 2, null);
            } else {
                Logger.DefaultImpls.trace$default(this.logger, "Missing revenue key in revenue event", null, 2, null);
            }
            dValueOf = null;
            String string5 = bundle.getString(KEY_COUNTRY_CODE);
            if (string5 == null) {
            }
            String string22 = bundle.getString(KEY_NETWORK_NAME);
            if (string22 == null) {
            }
            String string32 = bundle.getString(KEY_MAX_AD_UNIT_ID);
            if (string32 == null) {
            }
            String string42 = bundle.getString(KEY_THIRD_PARTY_AD_PLACEMENT_ID);
            return new AdRevenueData(null, dValueOf, strValidateString, strValidateString2, strValidateString3, string42 == null ? validateString(string42) : null, parseMaxAdFormatString(bundle.getString(KEY_AD_FORMAT)), 1, null);
        } catch (Exception e) {
            this.logger.trace("Failed to parse revenue Bundle", e);
            return null;
        }
    }

    private final String validateString(String str) {
        if (es2.f0(str) || str.length() > 500) {
            return null;
        }
        return str;
    }

    public final void onMessageReceived(final Bundle bundle) {
        bundle.getClass();
        this.logger.trace(new lm0() { // from class: hd1
            @Override // defpackage.lm0
            public final Object invoke() {
                return MaxAdRevenueListener.b(this.a, bundle);
            }
        });
        bo.d(this.scope, null, null, new AnonymousClass2(bundle, null), 3, null);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }
}
