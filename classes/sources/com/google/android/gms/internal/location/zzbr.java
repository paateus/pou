package com.google.android.gms.internal.location;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbr extends zzbs {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ zzbs e;

    public zzbr(zzbs zzbsVar, int i, int i2) {
        this.e = zzbsVar;
        this.c = i;
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final Object[] d() {
        return this.e.d();
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int e() {
        return this.e.e() + this.c;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int f() {
        return this.e.e() + this.c + this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbm.a(i, this.d, "index");
        return this.e.get(i + this.c);
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final boolean h() {
        return true;
    }

    @Override // com.google.android.gms.internal.location.zzbs
    /* renamed from: k */
    public final zzbs subList(int i, int i2) {
        zzbm.c(i, i2, this.d);
        zzbs zzbsVar = this.e;
        int i3 = this.c;
        return zzbsVar.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.location.zzbs, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
