package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzcj extends zzca {
    public static final zzca e = new zzcj(new Object[0], 0);
    public final transient Object[] c;
    public final transient int d;

    public zzcj(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzca, com.google.android.gms.internal.play_billing.zzbx
    public final int a(Object[] objArr, int i) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    public final int c() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbl.a(i, this.d, "index");
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    public final Object[] h() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
