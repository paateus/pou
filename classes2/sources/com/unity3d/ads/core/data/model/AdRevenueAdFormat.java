package com.unity3d.ads.core.data.model;

import defpackage.d50;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.l32;
import defpackage.n32;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AdRevenueAdFormat {
    private static final /* synthetic */ ic0 $ENTRIES;
    private static final /* synthetic */ AdRevenueAdFormat[] $VALUES;
    public static final Companion Companion;
    public static final AdRevenueAdFormat BANNER = new AdRevenueAdFormat("BANNER", 0);
    public static final AdRevenueAdFormat MREC = new AdRevenueAdFormat("MREC", 1);
    public static final AdRevenueAdFormat INTERSTITIAL = new AdRevenueAdFormat("INTERSTITIAL", 2);
    public static final AdRevenueAdFormat REWARDED = new AdRevenueAdFormat("REWARDED", 3);
    public static final AdRevenueAdFormat NATIVE = new AdRevenueAdFormat("NATIVE", 4);

    private static final /* synthetic */ AdRevenueAdFormat[] $values() {
        return new AdRevenueAdFormat[]{BANNER, MREC, INTERSTITIAL, REWARDED, NATIVE};
    }

    static {
        AdRevenueAdFormat[] adRevenueAdFormatArr$values = $values();
        $VALUES = adRevenueAdFormatArr$values;
        $ENTRIES = jc0.a(adRevenueAdFormatArr$values);
        Companion = new Companion(null);
    }

    private AdRevenueAdFormat(String str, int i) {
    }

    public static ic0 getEntries() {
        return $ENTRIES;
    }

    public static AdRevenueAdFormat valueOf(String str) {
        return (AdRevenueAdFormat) Enum.valueOf(AdRevenueAdFormat.class, str);
    }

    public static AdRevenueAdFormat[] values() {
        return (AdRevenueAdFormat[]) $VALUES.clone();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public final AdRevenueAdFormat fromString(String str) {
            Object objB;
            if (str == null) {
                return null;
            }
            try {
                l32.a aVar = l32.b;
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                objB = l32.b(AdRevenueAdFormat.valueOf(upperCase));
            } catch (Throwable th) {
                l32.a aVar2 = l32.b;
                objB = l32.b(n32.a(th));
            }
            return (AdRevenueAdFormat) (l32.g(objB) ? null : objB);
        }

        private Companion() {
        }
    }
}
