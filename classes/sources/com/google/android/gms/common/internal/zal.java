package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zal {
    public final SparseIntArray a;
    public GoogleApiAvailabilityLight b;

    public zal(GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        this.a = new SparseIntArray();
        Preconditions.i(googleApiAvailabilityLight);
        this.b = googleApiAvailabilityLight;
    }

    public final int a(Context context, int i) {
        return this.a.get(i, -1);
    }

    public final int b(Context context, Api.Client client) {
        Preconditions.i(context);
        Preconditions.i(client);
        int i = 0;
        if (!client.requiresGooglePlayServices()) {
            return 0;
        }
        int minApkVersion = client.getMinApkVersion();
        int iA = a(context, minApkVersion);
        if (iA != -1) {
            return iA;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= this.a.size()) {
                i = -1;
                break;
            }
            int iKeyAt = this.a.keyAt(i2);
            if (iKeyAt > minApkVersion && this.a.get(iKeyAt) == 0) {
                break;
            }
            i2++;
        }
        if (i == -1) {
            i = this.b.i(context, minApkVersion);
        }
        this.a.put(minApkVersion, i);
        return i;
    }

    public final void c() {
        this.a.clear();
    }

    public zal() {
        this(GoogleApiAvailability.p());
    }
}
