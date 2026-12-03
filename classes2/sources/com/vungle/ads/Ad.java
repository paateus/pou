package com.vungle.ads;

import defpackage.nk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface Ad {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static /* synthetic */ void load$default(Ad ad, String str, int i, Object obj) {
            if (obj != null) {
                nk.a("Super calls with default arguments not supported in this target, function: load");
                return;
            }
            if ((i & 1) != 0) {
                str = null;
            }
            ad.load(str);
        }
    }

    Boolean canPlayAd();

    void load();

    void load(VungleCSBData vungleCSBData);

    void load(String str);
}
