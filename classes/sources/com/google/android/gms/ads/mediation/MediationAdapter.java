package com.google.android.gms.ads.mediation;

import android.os.Bundle;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface MediationAdapter extends MediationExtrasReceiver {
    public static final int CAPABILITIES_DELAYED_IMPRESSIONS = 1;
    public static final int CAPABILITIES_FLOOR_CPM = 2;
    public static final int CAPABILITIES_RETURNS_CPM = 4;
    public static final Companion Companion = Companion.a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public static final int CAPABILITIES_DELAYED_IMPRESSIONS = 1;
        public static final int CAPABILITIES_FLOOR_CPM = 2;
        public static final int CAPABILITIES_RETURNS_CPM = 4;
        public static final /* synthetic */ Companion a = new Companion();

        private Companion() {
        }
    }

    void onDestroy();

    void onPause();

    void onResume();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AdapterInfoBuilder {
        public static final Companion Companion = new Companion(0);
        public int a;

        public final Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putInt("capabilities", this.a);
            return bundle;
        }

        public final AdapterInfoBuilder setCapabilities(int i) {
            this.a = i;
            return this;
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            private Companion() {
            }
        }
    }
}
