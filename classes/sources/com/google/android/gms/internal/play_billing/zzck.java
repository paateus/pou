package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzck extends zzca {
    public final /* synthetic */ zzcl c;

    public zzck(zzcl zzclVar) {
        Objects.requireNonNull(zzclVar);
        this.c = zzclVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbx
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzcl zzclVar = this.c;
        zzbl.a(i, zzclVar.e, "index");
        int i2 = i + i;
        Object obj = zzclVar.d[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzclVar.d[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.e;
    }
}
