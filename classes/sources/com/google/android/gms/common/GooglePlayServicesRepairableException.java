package com.google.android.gms.common;

import android.content.Intent;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {
    public final int b;

    public GooglePlayServicesRepairableException(int i, String str, Intent intent) {
        super(str, intent);
        this.b = i;
    }

    public int a() {
        return this.b;
    }
}
