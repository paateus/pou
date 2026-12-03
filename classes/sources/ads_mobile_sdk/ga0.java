package ads_mobile_sdk;

import ads_mobile_sdk.yh1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ga0 implements yh1.b {
    public static final ga0 a = new ga0();

    @Override // ads_mobile_sdk.yh1.b
    public final boolean a(int i) {
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : ha0.BILLING : ha0.UNWANTED : ha0.PHISHING : ha0.MALWARE : ha0.SAFE_OR_OTHER) != null;
    }
}
