package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzst extends zzsv {
    public zzst(Unsafe unsafe) {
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

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void c(Object obj, long j, boolean z) {
        if (zzsw.h) {
            zzsw.d(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzsw.e(obj, j, z ? (byte) 1 : (byte) 0);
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
