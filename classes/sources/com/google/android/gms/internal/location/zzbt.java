package com.google.android.gms.internal.location;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbt<E> extends zzbs<E> {
    public static final zzbs e = new zzbt(new Object[0], 0);
    public final transient Object[] c;
    public final transient int d;

    public zzbt(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final Object[] d() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int e() {
        return 0;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int f() {
        return this.d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbm.a(i, this.d, "index");
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final boolean h() {
        return false;
    }

    @Override // com.google.android.gms.internal.location.zzbs, com.google.android.gms.internal.location.zzbp
    public final int i(Object[] objArr, int i) {
        System.arraycopy(this.c, 0, objArr, 0, this.d);
        return this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
