package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzsu extends zzsv {
    public zzsu(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.consent_sdk.zzsw.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.consent_sdk.zzsw.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.consent_sdk.zzsw.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r4v0 'z' boolean)' in method call: com.google.android.gms.internal.consent_sdk.zzsw.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void c(Object obj, long j, boolean z) {
        if (zzsw.h) {
            zzsw.n(obj, j, z);
        } else {
            zzsw.o(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void d(Object obj, long j, byte b) {
        if (zzsw.h) {
            zzsw.d(obj, j, b);
        } else {
            zzsw.e(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void e(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void f(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final boolean g(Object obj, long j) {
        return zzsw.h ? zzsw.y(obj, j) : zzsw.z(obj, j);
    }
}
