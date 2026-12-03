package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import com.google.android.gms.ads.AdFormat;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MediationConfiguration {
    public static final String CUSTOM_EVENT_SERVER_PARAMETER_FIELD = "parameter";
    public static final Companion Companion = new Companion(0);
    public final AdFormat a;
    public final Bundle b;

    public MediationConfiguration(AdFormat adFormat, Bundle bundle) {
        adFormat.getClass();
        bundle.getClass();
        this.a = adFormat;
        this.b = bundle;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MediationConfiguration)) {
            return false;
        }
        MediationConfiguration mediationConfiguration = (MediationConfiguration) obj;
        return this.a == mediationConfiguration.a && vz0.a(this.b, mediationConfiguration.b);
    }

    public final AdFormat getFormat() {
        return this.a;
    }

    public final Bundle getServerParameters() {
        return this.b;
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
