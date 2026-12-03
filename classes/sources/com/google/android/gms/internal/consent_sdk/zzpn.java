package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzpn extends zzpp {
    public int b;
    public int c;
    public int d;

    public /* synthetic */ zzpn(byte[] bArr, int i, int i2, boolean z, zzpo zzpoVar) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.b = 0;
    }

    public final int a(int i) {
        int i2 = this.d;
        this.d = 0;
        int i3 = this.b + this.c;
        this.b = i3;
        if (i3 <= 0) {
            this.c = 0;
            return i2;
        }
        this.c = i3;
        this.b = 0;
        return i2;
    }
}
