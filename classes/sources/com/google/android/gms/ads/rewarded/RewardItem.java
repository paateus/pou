package com.google.android.gms.ads.rewarded;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface RewardItem {
    public static final Companion Companion = Companion.a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();
        public static final a b = new a();

        private Companion() {
        }

        public final RewardItem getDEFAULT_REWARD() {
            return b;
        }
    }

    int getAmount();

    String getType();
}
