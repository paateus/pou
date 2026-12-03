package com.google.android.gms.internal.common;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzaf extends zzah {
    public final transient zzah c;

    public zzaf(zzah zzahVar) {
        this.c = zzahVar;
    }

    public final int B(int i) {
        return (this.c.size() - 1) - i;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzah zzahVar = this.c;
        zzr.b(i, zzahVar.size(), "index");
        return zzahVar.get(B(i));
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final boolean h() {
        return this.c.h();
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.c.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return B(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzah
    public final zzah k() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.c.indexOf(obj);
        if (iIndexOf >= 0) {
            return B(iIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzah
    /* renamed from: o */
    public final zzah subList(int i, int i2) {
        zzah zzahVar = this.c;
        zzr.d(i, i2, zzahVar.size());
        return zzahVar.subList(zzahVar.size() - i2, zzahVar.size() - i).k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
