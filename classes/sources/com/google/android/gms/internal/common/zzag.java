package com.google.android.gms.internal.common;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzag extends zzah {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ zzah e;

    public zzag(zzah zzahVar, int i, int i2) {
        Objects.requireNonNull(zzahVar);
        this.e = zzahVar;
        this.c = i;
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final Object[] d() {
        return this.e.d();
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int e() {
        return this.e.e() + this.c;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final int f() {
        return this.e.e() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzr.b(i, this.d, "index");
        return this.e.get(i + this.c);
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.gms.internal.common.zzah
    /* renamed from: o */
    public final zzah subList(int i, int i2) {
        zzr.d(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
