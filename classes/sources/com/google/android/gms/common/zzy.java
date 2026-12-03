package com.google.android.gms.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class zzy {
    public static final zzy e = new zzy(true, 3, 1, null, null, -1);
    public final boolean a;
    public final String b;
    public final Throwable c;
    public final int d;

    public zzy(boolean z, int i, int i2, String str, Throwable th, long j) {
        this.a = z;
        this.d = i;
        this.b = str;
        this.c = th;
    }

    public static zzy a() {
        return e;
    }

    public static zzy b(String str, Throwable th) {
        return new zzy(false, 1, 5, str, th, -1L);
    }

    public /* synthetic */ zzy(boolean z, int i, int i2, String str, Throwable th, long j, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
